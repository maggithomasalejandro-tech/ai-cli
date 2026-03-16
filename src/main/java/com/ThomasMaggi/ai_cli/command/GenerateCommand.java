package com.ThomasMaggi.ai_cli.command;

import com.ThomasMaggi.ai_cli.service.AiService;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "generate", description = "Generate Java code using AI")
public class GenerateCommand implements Runnable {

    @Parameters(index = "0", description = "Description of the code to generate")
    private String description;

    private final AiService aiService;

    public GenerateCommand(AiService aiService) {
        this.aiService = aiService;
    }

    @Override
    public void run() {
        System.out.println("\n🤖 Generating code...\n");
        String result = aiService.ask("Generate Java code for the following: " + description + ". Only return the code, no explanations.");
        System.out.println(result);
    }
}
