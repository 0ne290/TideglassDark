package dev.tideglass.editor;

import com.intellij.openapi.Disposable;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.event.DocumentEvent;
import com.intellij.openapi.editor.event.DocumentListener;
import com.intellij.openapi.editor.markup.HighlighterLayer;
import com.intellij.openapi.editor.markup.HighlighterTargetArea;
import com.intellij.openapi.editor.markup.RangeHighlighter;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

final class TideglassEditorController implements Disposable {
    private static final int MAX_FILE_SIZE = 500_000;

    private final Editor editor;
    private final List<RangeHighlighter> highlighters = new ArrayList<>();
    private final AtomicBoolean queued = new AtomicBoolean(false);

    TideglassEditorController(Editor editor) {
        this.editor = editor;
        editor.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void documentChanged(@NotNull DocumentEvent event) {
                scheduleRebuild();
            }
        }, this);
        rebuild();
    }

    private boolean isCSharp() {
        var file = FileDocumentManager.getInstance().getFile(editor.getDocument());
        if (file == null) return false;
        String ext = file.getExtension();
        return "cs".equalsIgnoreCase(ext) || "csx".equalsIgnoreCase(ext);
    }

    private void scheduleRebuild() {
        if (!queued.compareAndSet(false, true)) return;
        ApplicationManager.getApplication().invokeLater(() -> {
            queued.set(false);
            if (!editor.isDisposed()) rebuild();
        });
    }

    private void rebuild() {
        clear();
        if (!isCSharp()) return;
        int length = editor.getDocument().getTextLength();
        if (length == 0 || length > MAX_FILE_SIZE) return;

        for (CSharpKeywordScanner.Span span : CSharpKeywordScanner.scan(editor.getDocument().getImmutableCharSequence())) {
            var key = switch (span.kind()) {
                case CONSTRUCTION -> TideglassKeys.CSHARP_KEYWORD_CONSTRUCTION;
                case PATTERN -> TideglassKeys.CSHARP_KEYWORD_PATTERN;
                case ASYNC -> TideglassKeys.CSHARP_KEYWORD_ASYNC;
            };
            highlighters.add(editor.getMarkupModel().addRangeHighlighter(
                key,
                span.start(),
                span.end(),
                HighlighterLayer.ADDITIONAL_SYNTAX + 10,
                HighlighterTargetArea.EXACT_RANGE
            ));
        }
    }

    private void clear() {
        for (RangeHighlighter h : highlighters) {
            if (h.isValid()) editor.getMarkupModel().removeHighlighter(h);
        }
        highlighters.clear();
    }

    @Override
    public void dispose() {
        clear();
    }
}
