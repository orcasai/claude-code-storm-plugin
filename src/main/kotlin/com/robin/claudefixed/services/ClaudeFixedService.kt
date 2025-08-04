package com.robin.claudefixed.services

import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.impl.SimpleDataContext
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.Service
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.Messages
import com.intellij.openapi.wm.ToolWindowManager

/**
 * Service to handle Claude communication without terminal interference
 */
@Service(Service.Level.PROJECT)
class ClaudeFixedService(private val project: Project) {

    /**
     * Send message to Claude using the original Claude Code plugin's functionality
     * but bypassing the terminal to avoid Meta key issues
     */
    fun sendToClaude(message: String) {
        ApplicationManager.getApplication().invokeLater {
            try {
                // Strategy 1: Try to use Claude Code's direct API if available
                sendViaClaudeAPI(message)
            } catch (e: Exception) {
                // Strategy 2: Fallback to triggering Claude Code actions
                sendViaClaudeAction(message)
            }
        }
    }

    private fun sendViaClaudeAPI(message: String) {
        // This would ideally call Claude Code's service directly
        // For now, we'll use the action-based approach
        throw NotImplementedError("Direct API access to be implemented")
    }

    private fun sendViaClaudeAction(message: String) {
        try {
            val actionManager = ActionManager.getInstance()
            
            // Try to get the Claude Code send action
            val claudeSendAction = actionManager.getAction("com.anthropic.code.plugin.actions.SendToClaudeAction")
            
            if (claudeSendAction != null) {
                // Create a context with our message
                val dataContext = SimpleDataContext.getProjectContext(project)
                val actionEvent = AnActionEvent.createFromDataContext(
                    "", null, dataContext
                )
                
                // Store our message temporarily and trigger the action
                // Note: This is a simplified approach - in reality we'd need to
                // integrate more deeply with Claude Code's API
                claudeSendAction.actionPerformed(actionEvent)
                
                // Show our custom response handling
                showClaudeResponse(message)
            } else {
                // Claude Code plugin not found or action not available
                Messages.showErrorDialog(
                    project,
                    "Claude Code plugin not found or not properly loaded.\n" +
                    "Please make sure Claude Code plugin is installed and enabled.",
                    "Claude Fixed - Error"
                )
            }
        } catch (e: Exception) {
            Messages.showErrorDialog(
                project,
                "Error communicating with Claude: ${e.message}\n\n" +
                "Make sure Claude Code plugin is properly installed.",
                "Claude Fixed - Error"
            )
        }
    }

    private fun showClaudeResponse(originalMessage: String) {
        // Open our tool window to show the conversation
        val toolWindowManager = ToolWindowManager.getInstance(project)
        val toolWindow = toolWindowManager.getToolWindow("Claude Fixed")
        
        toolWindow?.let {
            it.activate {
                // Add message to chat history
                addToChatHistory("You: $originalMessage")
                addToChatHistory("Claude: Processing your request... (Response will appear here)")
            }
        }
    }

    private fun addToChatHistory(message: String) {
        // This would integrate with our chat UI component
        // For now, just show a notification
        Messages.showInfoMessage(project, message, "Claude Fixed")
    }

    /**
     * Check if Claude Code plugin is available
     */
    fun isClaudeCodeAvailable(): Boolean {
        val actionManager = ActionManager.getInstance()
        return actionManager.getAction("com.anthropic.code.plugin.actions.SendToClaudeAction") != null
    }
}