import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Paste Job Message:");

        String msg = sc.nextLine();

        boolean scam =
                ScamDetector.detectScam(msg);

        int risk =
                RiskCalculator.calculateRisk(msg);

        System.out.println("Risk Score: "
                + risk + "%");

        if (scam)
            System.out.println("⚠ Scam Detected");
        else
            System.out.println("✅ Safe Message");

        String level;

        if (risk >= 60)
            level = "High";
        else if (risk >= 30)
            level = "Medium";
        else
            level = "Safe";

        HistoryManager.saveHistory(
                msg,
                risk,
                level);

        System.out.println(
                "Analysis Saved To Database Successfully");
        HistoryManager.showHistory();
        sc.close();
    }
}