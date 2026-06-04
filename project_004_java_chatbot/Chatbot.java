import java.util.HashMap;
import java.util.Scanner;
import java.util.Random;

public class Chatbot {
    private static HashMap<String, String[]> responses = new HashMap<>();
    private static Random rand = new Random();
    
    static {
        responses.put("hello|hi|hey", new String[]{"Hello!", "Hi there!", "Hey friend!"});
        responses.put("how are you", new String[]{"I'm doing great!", "All systems operational!"});
        responses.put("what is your name", new String[]{"I'm HackBot!", "Call me HackBot"});
        responses.put("joke|tell me a joke", new String[]{
            "Why do programmers prefer dark mode? Light attracts bugs!",
            "What's a computer's favorite beat? An algorithm!",
            "Why did the AI go to therapy? Too many layers!"
        });
        responses.put("help", new String[]{"Try: hello, how are you, tell me a joke, or bye"});
        responses.put("bye|exit|quit", new String[]{"Goodbye!", "See you later!", "Happy hacking!"});
    }
    
    public static String getResponse(String input) {
        input = input.toLowerCase().trim();
        
        for (String pattern : responses.keySet()) {
            for (String p : pattern.split("\\|")) {
                if (input.contains(p)) {
                    String[] opts = responses.get(pattern);
                    return opts[rand.nextInt(opts.length)];
                }
            }
        }
        return "Interesting! Tell me more. (Type 'help' for options)";
    }
    
    public static void main(String[] args) {
        System.out.println("🤖 HackBot AI Chatbot");
        System.out.println("Type 'bye' to exit");
        System.out.println("----------------------");
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.print("\nYou: ");
            String userInput = scanner.nextLine();
            String response = getResponse(userInput);
            System.out.println("Bot: " + response);
            
            if (userInput.equalsIgnoreCase("bye") || userInput.equalsIgnoreCase("exit")) {
                break;
            }
        }
        
        scanner.close();
        System.out.println("Thanks for chatting! 👋");
    }
}