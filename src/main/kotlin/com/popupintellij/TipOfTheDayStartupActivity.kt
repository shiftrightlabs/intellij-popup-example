package com.popupintellij

import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity
import com.intellij.openapi.wm.WindowManager
import javax.swing.SwingUtilities

class TipOfTheDayStartupActivity : ProjectActivity {
    override suspend fun execute(project: Project) {
        if (!TipOfTheDayDialog.canShow()) return

        SwingUtilities.invokeLater {
            val frame = WindowManager.getInstance().getFrame(project)
            TipOfTheDayDialog(frame).isVisible = true
        }
    }
}
