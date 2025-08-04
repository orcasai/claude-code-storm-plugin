package com.robin.claudefixed.ui

import com.intellij.openapi.project.Project
import com.intellij.ui.components.JBScrollPane
import com.intellij.ui.components.JBTextArea
import com.intellij.ui.components.JBTextField
import com.robin.claudefixed.services.ClaudeFixedService
import java.awt.BorderLayout
import java.awt.Dimension
import java.awt.event.KeyAdapter
import java.awt.event.KeyEvent
import javax.swing.*

/**
 * Chat interface for Claude Fixed
 * No terminal = no Meta key problems!
 */
class ClaudeFixedToolWindow(private val project: Project) : JPanel(BorderLayout()) {

    private val chatArea = JBTextArea().apply {
        isEditable = false
        lineWrap = true
        wrapStyleWord = true
        text = "Claude Fixed Chat Interface\n" +
               "🎉 German keyboard support - @ symbol works!\n" +
               "✅ No terminal interference\n" +
               "🚀 Use Ctrl+Q anywhere or type here\n\n"
    }
    
    private val inputField = JBTextField().apply {
        toolTipText = "Type your message here (@ symbol works perfectly!)"
    }
    
    private val sendButton = JButton("Send (Enter)").apply {
        preferredSize = Dimension(100, inputField.preferredSize.height)
    }
    
    private val claudeService = project.getService(ClaudeFixedService::class.java)

    init {
        setupUI()
        setupEventHandlers()
    }

    private fun setupUI() {
        // Chat area with scroll
        val scrollPane = JBScrollPane(chatArea).apply {
            preferredSize = Dimension(400, 300)
        }
        add(scrollPane, BorderLayout.CENTER)

        // Input panel
        val inputPanel = JPanel(BorderLayout()).apply {
            add(inputField, BorderLayout.CENTER)
            add(sendButton, BorderLayout.EAST)
            border = BorderFactory.createEmptyBorder(5, 5, 5, 5)
        }
        add(inputPanel, BorderLayout.SOUTH)

        // Status panel
        val statusPanel = JPanel(BorderLayout()).apply {
            val statusLabel = JLabel(getStatusText())
            add(statusLabel, BorderLayout.WEST)
            border = BorderFactory.createEmptyBorder(5, 5, 5, 5)
        }
        add(statusPanel, BorderLayout.NORTH)
    }

    private fun setupEventHandlers() {
        // Send on Enter key
        inputField.addKeyListener(object : KeyAdapter() {
            override fun keyPressed(e: KeyEvent) {
                if (e.keyCode == KeyEvent.VK_ENTER) {
                    sendMessage()
                }
            }
        })

        // Send button click
        sendButton.addActionListener {
            sendMessage()
        }
    }

    private fun sendMessage() {
        val message = inputField.text.trim()
        if (message.isEmpty()) return

        // Add message to chat
        appendToChat("You: $message")
        
        // Clear input
        inputField.text = ""
        
        // Send to Claude
        claudeService.sendToClaude(message)
        
        // Show processing message
        appendToChat("Claude: Processing your message...")
    }

    private fun appendToChat(message: String) {
        SwingUtilities.invokeLater {
            chatArea.text += "\n$message"
            chatArea.caretPosition = chatArea.document.length
        }
    }

    private fun getStatusText(): String {
        return if (claudeService.isClaudeCodeAvailable()) {
            "✅ Claude Code plugin detected - Ready to chat!"
        } else {
            "❌ Claude Code plugin not found - Please install and enable it"
        }
    }

    fun focusInput() {
        SwingUtilities.invokeLater {
            inputField.requestFocusInWindow()
        }
    }

    fun appendClaudeResponse(response: String) {
        appendToChat("Claude: $response")
    }
}