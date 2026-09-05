<p align="center">
  <img src="src/main/resources/META-INF/pluginIcon.svg" width="96" alt="Tideglass Dark logo">
</p>

<h1 align="center">Tideglass Dark</h1>

<p align="center">
  <strong>Dark UI theme and editor color scheme for IntelliJ-based IDEs.</strong>
</p>

<p align="center">
  Expressive semantic colors, deep blue-slate surfaces, and a restrained cold palette designed for long development sessions.
</p>

## Preview

### C# editor

![Tideglass Dark — C# editor](docs/screenshots/csharp-editor.png)

<details>
<summary>More screenshots</summary>

### Markdown

![Tideglass Dark — Markdown](docs/screenshots/markdown.png)

### JSON

![Tideglass Dark — JSON](docs/screenshots/json.png)

### Rider UI

![Tideglass Dark — Rider UI](docs/screenshots/rider-ui.png)

</details>

## Highlights

- **Full dark UI theme** for tool windows, tabs, popups, menus, controls, status areas, and editor chrome.
- **Semantic editor color scheme** with distinct visual roles for types, methods, parameters, locals, fields, namespaces, control flow, control transfer, literals, punctuation, and brackets where the host IDE exposes them.
- **Cold executable-code palette:** blue, cyan, mint, and jade.
- **Restrained warm data channel:** amber/gold for strings, numbers, constants, and other value-like content.
- **C# semantic accents** for:
  - construction keywords — `new`, `typeof`, `sizeof`, `nameof`, `stackalloc`;
  - pattern keywords — `is`, `not`, `and`, `or`, `when`, `as`;
  - `async` / `await`.
- Color mappings for common project files including C#, JSON, YAML, Docker/Docker Compose, Markdown, Protobuf, HTML/CSS, JavaScript/TypeScript, PowerShell, Bash, Python, SQL, XML, and MSBuild-style files.
- **No telemetry, analytics, accounts, or network requests.**

## Compatibility

### 1.0.1 compatibility fix

Version 1.0.1 removes a problematic IntelliJ Platform `ApplicationManager` linkage from the small C# editor overlay and schedules rebuilds directly on the Swing EDT. This change is intended to resolve Plugin Verifier errors reported against IntelliJ Platform 2026.2.x and 2026.3 EAP.


Tideglass Dark targets **IntelliJ Platform 2026.2 (`262`) and later**.

The plugin declares only the common IntelliJ Platform module dependency, so it is designed to load in IntelliJ-based IDEs that provide that platform module. Product- and language-specific color keys are used only where the host IDE exposes them.

> The current 1.0.0 visual release has been tested primarily in **JetBrains Rider 2026.2**. Before claiming product-specific support in Marketplace metadata, verify the plugin with JetBrains Plugin Verifier and smoke-test the desired IDE.

## Installation

### JetBrains Marketplace

After the Marketplace release is approved, search for **Tideglass Dark** in:

`Settings / Preferences → Plugins → Marketplace`

### Manual installation

1. Download the plugin ZIP from the GitHub Releases page.
2. Open `Settings / Preferences → Plugins`.
3. Click the gear icon.
4. Choose **Install Plugin from Disk…**
5. Select the Tideglass Dark ZIP.
6. Restart the IDE if requested.
7. Select **Tideglass Dark** under Appearance.

## Build from source

Requirements:

- JDK 25
- Internet access for Gradle / IntelliJ Platform dependencies

### Windows

```powershell
$env:JAVA_HOME = "C:\Path\To\jdk-25"
.\build.ps1
```

### Linux / macOS

```bash
export JAVA_HOME=/path/to/jdk-25
./build.sh
```

The installable plugin ZIP is created under:

```text
build/distributions/
```

The Gradle project uses the IntelliJ Platform Gradle Plugin and builds against IntelliJ Platform 2026.2.

## Project layout

```text
.
├── src/main/java/dev/tideglass/editor/     # Small editor overlay for selected C# keyword roles
├── src/main/resources/META-INF/            # Plugin metadata and icon
├── src/main/resources/themes/               # UI theme + editor color scheme
├── docs/screenshots/                        # Marketplace / README screenshots
├── build.gradle.kts
├── settings.gradle.kts
├── build.ps1
├── build.sh
├── LICENSE
└── README.md
```

## Design philosophy

Tideglass Dark treats color as a visual grammar rather than decoration.

- Hue communicates semantic family.
- Executable code stays predominantly cold.
- Warm colors are scarce and mostly represent data/value-like content.
- Geometry (`{}`, `()`, `[]`, operators, punctuation) is visually distinct without becoming a rainbow.
- The theme favors semantic separation and focusability while avoiding excessive saturation.

## Privacy

Tideglass Dark does not collect telemetry, analytics, usage data, or personal information and does not make network requests.

## Contributing

Issues and pull requests are welcome. For visual changes, please include:

- the affected IDE and version;
- the language/file type;
- a screenshot;
- the relevant token/UI element;
- what you expected to see.

Changes to the core palette should be conservative: consistency is more important than adding another color.

## Support

Tideglass Dark is free. Optional donations are documented on the static support page under [`docs/support/`](docs/support/).

For JetBrains Marketplace, publish that page with GitHub Pages and use its HTTPS URL in **Monetization → Donation link**.

## License

Tideglass Dark is released under the [MIT License](LICENSE).
