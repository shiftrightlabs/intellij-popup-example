package com.popupintellij

data class Tip(val title: String, val body: String)

val TIPS = listOf(
    Tip(
        title = "Multi-Cursor Editing",
        body = "Use <kbd>Alt+Click</kbd> to place multiple cursors and edit several lines at once. " +
                "You can also use <kbd>Ctrl+Shift+Alt+J</kbd> to select all occurrences of the current selection."
    ),
    Tip(
        title = "Search Everywhere",
        body = "Press <kbd>Shift</kbd> twice to open Search Everywhere — find files, classes, symbols, " +
                "actions, and settings all in one place. Use <kbd>Ctrl+Shift+N</kbd> to jump straight to a file by name."
    ),
    Tip(
        title = "Integrated Terminal",
        body = "Toggle the built-in terminal with <kbd>Alt+F12</kbd>. You can create multiple terminal tabs, " +
                "rename them, and switch between shells."
    ),
    Tip(
        title = "Distraction Free Mode",
        body = "Enter distraction-free mode via <b>View → Appearance → Enter Distraction Free Mode</b> or " +
                "toggle full screen with <kbd>Ctrl+Shift+F12</kbd> to hide all tool windows. " +
                "Press <kbd>Ctrl+Shift+F12</kbd> again to restore them."
    ),
    Tip(
        title = "Emmet Abbreviations",
        body = "In HTML/CSS files, type an Emmet abbreviation like <code>ul>li*5</code> and press " +
                "<kbd>Tab</kbd> to expand it into full markup instantly."
    ),
    Tip(
        title = "Keyboard Shortcuts Cheat Sheet",
        body = "Here are some essential shortcuts to supercharge your workflow:" +
                "<br><br><kbd>Ctrl+Shift+A</kbd> — Find Action. Your gateway to every IntelliJ command." +
                "<br><br><kbd>Alt+1</kbd> — Toggle the Project tool window to navigate your files." +
                "<br><br><kbd>Ctrl+/</kbd> — Toggle line comments. Works with multiple lines selected too." +
                "<br><br><kbd>Alt+Shift+Up</kbd> / <kbd>Alt+Shift+Down</kbd> — Move the current line up or down." +
                "<br><br><kbd>Ctrl+D</kbd> — Duplicate the current line or selection below." +
                "<br><br><kbd>Ctrl+Y</kbd> — Delete the entire current line without needing to select it first." +
                "<br><br><kbd>Ctrl+G</kbd> — Go to a specific line number. Handy in large files." +
                "<br><br><kbd>Ctrl+Shift+F</kbd> — Find in Files. Search across your entire project." +
                "<br><br>Try practicing these one at a time until they become muscle memory!"
    ),
)
