package dev.tideglass.editor;

import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.event.EditorFactoryEvent;
import com.intellij.openapi.editor.event.EditorFactoryListener;
import com.intellij.openapi.util.Disposer;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.WeakHashMap;

public final class TideglassEditorFactoryListener implements EditorFactoryListener {
    private final Map<Editor, TideglassEditorController> controllers = new WeakHashMap<>();

    @Override
    public void editorCreated(@NotNull EditorFactoryEvent event) {
        Editor editor = event.getEditor();
        if (editor.isOneLineMode() || editor.isViewer()) return;
        TideglassEditorController controller = new TideglassEditorController(editor);
        synchronized (controllers) { controllers.put(editor, controller); }
    }

    @Override
    public void editorReleased(@NotNull EditorFactoryEvent event) {
        TideglassEditorController controller;
        synchronized (controllers) { controller = controllers.remove(event.getEditor()); }
        if (controller != null) Disposer.dispose(controller);
    }
}
