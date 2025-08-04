package com.robin.claudefixed

import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.ui.content.ContentFactory
import com.robin.claudefixed.ui.ClaudeFixedToolWindow

/**
 * Factory to create the Claude Fixed tool window
 */
class ClaudeFixedToolWindowFactory : ToolWindowFactory {

    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        val claudeFixedWindow = ClaudeFixedToolWindow(project)
        val contentFactory = ContentFactory.getInstance()
        val content = contentFactory.createContent(claudeFixedWindow, "", false)
        toolWindow.contentManager.addContent(content)
    }
}