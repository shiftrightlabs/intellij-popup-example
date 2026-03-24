package com.popupintellij

import com.intellij.ide.util.PropertiesComponent
import com.intellij.ui.JBColor
import com.intellij.util.ui.JBUI
import com.intellij.util.ui.UIUtil
import java.awt.*
import javax.swing.*
import javax.swing.border.EmptyBorder
import javax.swing.event.HyperlinkEvent

private const val SUPPRESS_KEY = "tipOfTheDay.suppressUntil"
private const val LAST_INDEX_KEY = "tipOfTheDay.lastIndex"
private const val ONE_WEEK_MS = 7L * 24 * 60 * 60 * 1000

class TipOfTheDayDialog(owner: Frame?) : JDialog(owner, "Tip of the Day", true) {

    private var currentIndex: Int
    private val titleLabel = JLabel()
    private val bodyPane = JEditorPane()
    private val counterLabel = JLabel()
    private val suppressCheckBox = JCheckBox("Don't show again for a week")

    init {
        val props = PropertiesComponent.getInstance()
        currentIndex = props.getInt(LAST_INDEX_KEY, 0) % TIPS.size

        defaultCloseOperation = DISPOSE_ON_CLOSE
        isResizable = false
        preferredSize = JBUI.size(520, 380)

        contentPane = buildUI()
        pack()
        setLocationRelativeTo(owner)

        updateContent()
    }

    private fun buildUI(): JPanel {
        val root = JPanel(BorderLayout())
        root.border = EmptyBorder(0, 0, 0, 0)

        // Header
        val header = JLabel("TIP OF THE DAY")
        header.font = header.font.deriveFont(Font.BOLD, JBUI.scaleFontSize(11f).toFloat())
        header.foreground = JBColor(Color(120, 120, 120), Color(150, 150, 150))
        header.border = JBUI.Borders.empty(16, 20, 0, 20)
        root.add(header, BorderLayout.NORTH)

        // Content
        val contentPanel = JPanel(BorderLayout())
        contentPanel.border = JBUI.Borders.empty(12, 20, 16, 20)
        contentPanel.isOpaque = false

        titleLabel.font = titleLabel.font.deriveFont(Font.BOLD, JBUI.scaleFontSize(18f).toFloat())
        titleLabel.foreground = JBUI.CurrentTheme.Link.Foreground.ENABLED
        titleLabel.border = JBUI.Borders.emptyBottom(12)
        contentPanel.add(titleLabel, BorderLayout.NORTH)

        bodyPane.apply {
            contentType = "text/html"
            isEditable = false
            isOpaque = false
            border = null
            putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, true)
            font = UIUtil.getLabelFont().deriveFont(JBUI.scaleFontSize(14f))
            addHyperlinkListener { e ->
                if (e.eventType == HyperlinkEvent.EventType.ACTIVATED) {
                    Desktop.getDesktop().browse(e.url.toURI())
                }
            }
        }

        val scrollPane = JScrollPane(bodyPane)
        scrollPane.border = null
        scrollPane.isOpaque = false
        scrollPane.viewport.isOpaque = false
        contentPanel.add(scrollPane, BorderLayout.CENTER)

        root.add(contentPanel, BorderLayout.CENTER)

        // Footer
        root.add(buildFooter(), BorderLayout.SOUTH)

        return root
    }

    private fun buildFooter(): JPanel {
        val footer = JPanel(BorderLayout())
        footer.border = JBUI.Borders.compound(
            JBUI.Borders.customLineTop(JBColor.border()),
            JBUI.Borders.empty(12, 20)
        )

        // Left: suppress checkbox
        suppressCheckBox.font = suppressCheckBox.font.deriveFont(JBUI.scaleFontSize(12f))
        footer.add(suppressCheckBox, BorderLayout.WEST)

        // Right: nav + close
        val rightPanel = JPanel(FlowLayout(FlowLayout.RIGHT, JBUI.scale(6), 0))
        rightPanel.isOpaque = false

        val prevBtn = JButton("\u2190").apply {
            toolTipText = "Previous tip"
            preferredSize = JBUI.size(32, 32)
            addActionListener { navigate(-1) }
        }

        counterLabel.font = counterLabel.font.deriveFont(JBUI.scaleFontSize(12f))
        counterLabel.foreground = JBColor(Color(120, 120, 120), Color(150, 150, 150))
        counterLabel.horizontalAlignment = SwingConstants.CENTER
        counterLabel.preferredSize = Dimension(JBUI.scale(44), JBUI.scale(32))

        val nextBtn = JButton("\u2192").apply {
            toolTipText = "Next tip"
            preferredSize = JBUI.size(32, 32)
            addActionListener { navigate(1) }
        }

        val closeBtn = JButton("Close").apply {
            addActionListener { closeDialog() }
        }

        rightPanel.add(prevBtn)
        rightPanel.add(counterLabel)
        rightPanel.add(nextBtn)
        rightPanel.add(closeBtn)

        footer.add(rightPanel, BorderLayout.EAST)

        return footer
    }

    private fun navigate(direction: Int) {
        currentIndex = (currentIndex + direction + TIPS.size) % TIPS.size
        PropertiesComponent.getInstance().setValue(LAST_INDEX_KEY, currentIndex, 0)
        updateContent()
    }

    private fun updateContent() {
        val tip = TIPS[currentIndex]
        titleLabel.text = tip.title

        val fg = UIUtil.getLabelForeground()
        val hex = String.format("#%02x%02x%02x", fg.red, fg.green, fg.blue)
        val kbdBg = if (JBColor.isBright()) "#e8e8e8" else "#3c3c3c"
        val kbdBorder = if (JBColor.isBright()) "#b0b0b0" else "#606060"
        val codeBg = if (JBColor.isBright()) "#f0f0f0" else "#2b2b2b"
        val fontSize = JBUI.scaleFontSize(14f).toInt()
        val kbdFontSize = JBUI.scaleFontSize(12f).toInt()
        val codeFontSize = JBUI.scaleFontSize(13f).toInt()

        // JEditorPane uses HTML 3.2 — no <style>, <kbd>, or <code> support.
        // Replace with inline-styled <span> tags.
        val styledBody = tip.body
            .replace("<kbd>", "<span style=\"background-color: $kbdBg; border: 1px solid $kbdBorder; padding: 1px 6px; font-size: ${kbdFontSize}pt; font-family: monospace;\">")
            .replace("</kbd>", "</span>")
            .replace("<code>", "<span style=\"background-color: $codeBg; padding: 2px 6px; font-size: ${codeFontSize}pt; font-family: monospace;\">")
            .replace("</code>", "</span>")

        bodyPane.text = "<html><body style=\"margin: 0; font-family: ${UIUtil.getLabelFont().family}; font-size: ${fontSize}pt; color: $hex;\">$styledBody</body></html>"
        bodyPane.caretPosition = 0

        counterLabel.text = "${currentIndex + 1} / ${TIPS.size}"
    }

    private fun closeDialog() {
        if (suppressCheckBox.isSelected) {
            val props = PropertiesComponent.getInstance()
            props.setValue(SUPPRESS_KEY, (System.currentTimeMillis() + ONE_WEEK_MS).toString())
        }
        dispose()
    }

    companion object {
        fun canShow(): Boolean {
            val props = PropertiesComponent.getInstance()
            val suppressUntil = props.getValue(SUPPRESS_KEY)?.toLongOrNull() ?: 0L
            return System.currentTimeMillis() >= suppressUntil
        }
    }
}
