package com.ThomasMaggi.ai_cli;

import com.ThomasMaggi.ai_cli.command.AnalyzeCommand;
import com.ThomasMaggi.ai_cli.command.GenerateCommand;
import com.ThomasMaggi.ai_cli.command.SummarizeCommand;
import com.ThomasMaggi.ai_cli.service.AiService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@SpringBootApplication
@Command(name = "ai-cli", description = "AI-powered CLI tool")
public class AiCliApplication implements CommandLineRunner {

    private final AiService aiService;

    public AiCliApplication(AiService aiService) {
        this.aiService = aiService;
    }

    public static void main(String[] args) {
        SpringApplication.run(AiCliApplication.class, args);
    }

    @Override
    public void run(String... args) {
        CommandLine cmd = new CommandLine(this);
        cmd.addSubcommand("summarize", new SummarizeCommand(aiService));
        cmd.addSubcommand("generate", new GenerateCommand(aiService));
        cmd.addSubcommand("analyze", new AnalyzeCommand(aiService));

        if (args.length == 0) {
            cmd.usage(System.out);
        } else {
            cmd.execute(args);
        }
    }
}
