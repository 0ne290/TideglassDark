# Tideglass Dark architecture

## Scope

Tideglass Dark consists of two layers:

1. A standard IntelliJ Platform UI theme and editor color scheme.
2. A small editor overlay that adds selected C# lexical keyword distinctions.

The UI/editor theme is the primary product. The overlay is intentionally conservative.

## Platform compatibility

The plugin depends only on `com.intellij.modules.platform`. It does not use Rider-specific Java APIs.

Language- or product-specific color keys in the editor scheme are harmless when the host IDE does not expose them; the relevant keys simply do not participate in highlighting.

The current visual release has been tested primarily in Rider 2026.2. Other IntelliJ-based IDEs should be verified before product-specific compatibility claims are made.

## C# overlay

The frontend overlay recognizes only a few lexical categories in `.cs` / `.csx` files:

- construction: `new`, `typeof`, `sizeof`, `nameof`, `stackalloc`;
- pattern logic: `is`, `not`, `and`, `or`, `when`, `as`;
- async: `async`, `await`.

It deliberately does **not** implement custom AST rails, scope renderers, method-declaration heuristics, or lexical symbol-usage highlighting. Those experimental mechanisms were removed because the stable release favors predictable native IDE behavior.

## Principle

The plugin should layer small, reliable distinctions over the host IDE rather than attempting to replace the IDE's semantic highlighter or structural renderer.
