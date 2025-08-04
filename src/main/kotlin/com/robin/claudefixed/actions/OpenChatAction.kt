package com.robin.claudefixed.actions

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.wm.ToolWindowManager
import com.robin.claudefixed.ui.ClaudeFixedToolWindow

/**
 * Action to open the Claude Fixed chat tool window
 * Shortcut: Ctrl+Shift+Q
 */
class OpenChatAction : AnAction() {

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        
        // Open/focus the Claude Fixed tool window
        val toolWindowManager = ToolWindowManager.getInstance(project)
        val toolWindow = toolWindowManager.getToolWindow("Claude Fixed")
        
        toolWindow?.let {
            it.activate {
                // Focus on the input field when tool window opens
                val content = it.contentManager.getContent(0)
                val chatWindow = content?.component as? ClaudeFixedToolWindow
                chatWindow?.focusInput()
            }
        }
    }

    override fun update(e: AnActionEvent) {
        e.presentation.isEnabledAndVisible = e.project != null
    }
}