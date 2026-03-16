package com.ThomasMaggi.ai_cli.command;

import com.ThomasMaggi.ai_cli.service.AiService;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "analyze", description = "Analyze Java code using AI")
public class AnalyzeCommand implements Runnable {

    @Parameters(index = "0", description = "Code to analyze")
    private String code;

    private final AiService aiService;

    public AnalyzeCommand(AiService aiService) {
        this.aiService = aiService;
    }

    @Override
    public void run() {
        System.out.println("\n🤖 Analyzing code...\n");
        String result = aiService.ask("Analyze the following Java code and suggest improvements: " + code);
        System.out.println(result);
    }
}
