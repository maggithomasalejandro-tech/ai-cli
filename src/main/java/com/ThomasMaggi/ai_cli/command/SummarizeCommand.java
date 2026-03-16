package com.ThomasMaggi.ai_cli.command;

import com.ThomasMaggi.ai_cli.service.AiService;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "summarize", description = "Summarize a text using AI")
public class SummarizeCommand implements Runnable {

    @Parameters(index = "0", description = "Text to summarize")
    private String text;

    private final AiService aiService;

    public SummarizeCommand(AiService aiService) {
        this.aiService = aiService;
    }

    @Override
    public void run() {
        System.out.println("\n🤖 Summarizing...\n");
        String result = aiService.ask("Summarize the following text concisely: " + text);
        System.out.println(result);
    }
}
