# AI CLI Tool

A command-line interface powered by AI, built with Java 21 and Spring Boot 3.
Developed as part of my backend development portfolio.

I built this to explore AI API integration and modern Java features,
focusing on building something actually useful rather than just a tutorial project.

## What it does

Three commands that use a large language model to assist with development tasks:

- **summarize** — condenses any text into a concise summary
- **generate** — writes Java code from a plain English description
- **analyze** — reviews your code and suggests improvements

## Tech Stack

- Java 21
- Spring Boot 3.5
- Groq API (llama-3.3-70b-versatile)
- Picocli
- Maven

## Setup

1. Get a free API key at [console.groq.com](https://console.groq.com)
2. Clone the repository
```bash
   git clone https://github.com/maggithomasalejandro-tech/ai-cli.git
```
3. Set the environment variable
```bash
   export GROQ_API_KEY=your_api_key_here
```
4. Run the project from IntelliJ or build the JAR:
```bash
   mvn clean package
   java -jar target/ai-cli.jar summarize "your text here"
```

## Usage examples

### Summarize a text
```bash
java -jar ai-cli.jar summarize "Java is a class-based, object-oriented programming language designed to have as few implementation dependencies as possible."
```
```
Java is a class-based, object-oriented programming language.
```

### Generate code
```bash
java -jar ai-cli.jar generate "a method that sorts a list of integers"
```
```java
import java.util.Arrays;
public class Main {
    public static int[] sortList(int[] numbers) {
        Arrays.sort(numbers);
        return numbers;
    }
}
```

### Analyze code
```bash
java -jar ai-cli.jar analyze "public int sum(int a, int b) { return a - b; }"
```
```
The method uses subtraction instead of addition — logical error detected.
Suggested fix: return a + b, with overflow validation.
```

## Author

Thomas Alejandro Maggi — [GitHub](https://github.com/maggithomasalejandro-tech) · [LinkedIn](https://www.linkedin.com/in/thomas-maggi/)