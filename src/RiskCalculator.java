public class RiskCalculator {

    public static int calculateRisk(String message) {

        int score = 0;

        message = message.toLowerCase();

        if(message.contains("fee"))
            score += 40;

        if(message.contains("payment"))
            score += 30;

        if(message.contains("urgent"))
            score += 20;

        if(message.contains("click here"))
            score += 30;

        return score;
    }
}