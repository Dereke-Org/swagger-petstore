# Indentation Guidelines

This project uses **tab-based indentation** for all source code files.

## Overview

All source files in this repository use tabs for indentation instead of spaces. This provides several benefits:
- Developers can configure their preferred visual width in their editors
- More efficient storage (1 tab character vs. multiple spaces)
- Clearer separation between indentation and alignment

## File Types

The following file types use tab indentation:

- **Java files (*.java)**: 1 tab = 4 spaces visual width
- **XML files (*.xml)**: 1 tab = 4 spaces visual width
- **YAML files (*.yml, *.yaml)**: 1 tab = 2 spaces visual width
- **Python files (*.py)**: 1 tab = 4 spaces visual width
- **Shell scripts (*.sh)**: 1 tab = 4 spaces visual width

## Editor Configuration

The repository includes an `.editorconfig` file that automatically configures most modern editors to use tab indentation. Editors that support EditorConfig include:

- Visual Studio Code
- IntelliJ IDEA
- Eclipse
- Sublime Text
- Vim (with plugin)
- Emacs (with plugin)

## Special Cases

### JavaDoc Comments

JavaDoc comments follow standard Java conventions with a single space before the asterisk:

```java
/**
 * This is a JavaDoc comment
 * with proper alignment
 */
```

### Alignment vs. Indentation

- **Indentation** (hierarchy/nesting): Use tabs
- **Alignment** (visual alignment of code elements): May use spaces after initial tabs

## Contributing

When contributing code, please ensure:

1. Your editor is configured to use tabs (see `.editorconfig`)
2. Do not mix tabs and spaces for indentation
3. Follow the tab width conventions for each file type
4. Existing code style is maintained

## Verification

To verify that your changes use proper tab indentation, you can run:

```bash
# Check for files with space indentation
find . -name "*.java" -o -name "*.xml" -o -name "*.yml" -o -name "*.yaml" -o -name "*.py" | \
  xargs grep -l "^    " | grep -v target
```

An empty result indicates all files use tab indentation.
