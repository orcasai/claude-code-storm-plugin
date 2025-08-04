package com.robin.claudefixed.actions

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.Messages
import com.robin.claudefixed.services.ClaudeFixedService

/**
 * Main Action: Ctrl+Q to send to Claude
 * - If text is selected: send directly to Claude
 * - If no selection: open input dialog
 */
class SendToClaudeFixedAction : AnAction() {

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val editor = e.getData(CommonDataKeys.EDITOR)
        
        val claudeService = project.getService(ClaudeFixedService::class.java)
        
        // Get selected text or open input dialog
        val textToSend = getTextToSend(project, editor)
        
        if (textToSend.isNotEmpty()) {
            claudeService.sendToClaude(textToSend)
        }
    }

    private fun getTextToSend(project: Project, editor: Editor?): String {
        // Try to get selected text first
        val selectedText = editor?.selectionModel?.selectedText
        
        return if (!selectedText.isNullOrEmpty()) {
            selectedText
        } else {
            // No selection, open input dialog
            Messages.showInputDialog(
                project,
                "Enter your message to Claude:\n(@ symbol works perfectly! 🎉)",
                "Claude Fixed - Send Message",
                Messages.getQuestionIcon()
            ) ?: ""
        }
    }

    override fun update(e: AnActionEvent) {
        // Always enable the action
        e.presentation.isEnabledAndVisible = e.project != null
    }
}