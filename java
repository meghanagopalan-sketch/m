import java.util.Scanner;
import com.sun.speech.freetts.Voice;
import com.sun.speech.freetts.VoiceManager;

public class PersonalAssistant {

    private static final String VOICENAME = "kevin16";

    public static void speak(String text) {
        Voice voice;
        VoiceManager vm = VoiceManager.getInstance();
        voice = vm.getVoice(VOICENAME);
        if (voice != null) {
            voice.allocate();
            voice.speak(text);
            voice.deallocate();
        } else {
            System.out.println("Voice not found.");
        }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("👋 Hello! I’m your personal AI assistant.");
        speak("Hello! I’m your personal AI assistant.");

        while (true) {
            System.out.print("\nYou: ");
            String input = scanner.nextLine().toLowerCase();

            if (input.contains("time")) {
                String time = java.time.LocalTime.now().toString();
                System.out.println("Assistant: Current time is " + time);
                speak("Current time is " + time);
            } 
            else if (input.contains("name")) {
                System.out.println("Assistant: I’m your personal AI assistant.");
                speak("I am your personal A I assistant.");
            } 
            else if (input.contains("hello")) {
                System.out.println("Assistant: Hello there! How can I help you?");
                speak("Hello there! How can I help you?");
            } 
            else if (input.contains("exit") || input.contains("stop")) {
                System.out.println("Assistant: Goodbye!");
                speak("Goodbye!");
                break;
            } 
            else {
                System.out.println("Assistant: Sorry, I didn’t understand that.");
                speak("Sorry, I didn’t understand that.");
            }
        }

        scanner.close();
    }
}


