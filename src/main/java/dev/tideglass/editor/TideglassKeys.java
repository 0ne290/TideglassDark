package dev.tideglass.editor;

import com.intellij.openapi.editor.colors.TextAttributesKey;

public final class TideglassKeys {
    private TideglassKeys() {}

    public static final TextAttributesKey CSHARP_KEYWORD_CONSTRUCTION =
        TextAttributesKey.createTextAttributesKey("TIDEGLASS.CSHARP.KEYWORD_CONSTRUCTION");
    public static final TextAttributesKey CSHARP_KEYWORD_PATTERN =
        TextAttributesKey.createTextAttributesKey("TIDEGLASS.CSHARP.KEYWORD_PATTERN");
    public static final TextAttributesKey CSHARP_KEYWORD_ASYNC =
        TextAttributesKey.createTextAttributesKey("TIDEGLASS.CSHARP.KEYWORD_ASYNC");
}
