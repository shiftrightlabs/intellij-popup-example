package com.popupintellij

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.wm.WindowManager
import javax.swing.SwingUtilities

class ShowTipAction : AnAction() {
    override fun actionPerformed(e: AnActionEvent) {
        val frame = e.project?.let { WindowManager.getInstance().getFrame(it) }
        SwingUtilities.invokeLater {
            TipOfTheDayDialog(frame).isVisible = true
        }
    }
}
