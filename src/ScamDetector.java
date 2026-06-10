public class ScamDetector {

    public static boolean detectScam(String message) {

        message = message.toLowerCase();

        return message.contains("fee")
            || message.contains("payment")
            || message.contains("urgent")
            || message.contains("click here");
    }
}