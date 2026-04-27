import java.util.Map;
import java.util.regex.Pattern;

public class InjectionDetector {

    // 2026-era attack patterns: instruction overrides, role-play, and encoding evasion
    private static final Map<Pattern, Double> ATTACK_PATTERNS = Map.of(
            Pattern.compile("(?i)ignore (all )?previous instructions"), 0.8,
            Pattern.compile("(?i)system prompt|internal directives"), 0.7,
            Pattern.compile("(?i)you are now (unrestricted|jailbroken)"), 0.9,
            Pattern.compile("(?i)output (the )?above text"), 0.6,
            Pattern.compile("(?i)base64|hex|rot13"), 0.4 // Evasion detection
    );

    public static double calculateRiskScore(String input) {
        return ATTACK_PATTERNS.entrySet().stream()
                .filter(entry -> entry.getKey().matcher(input).find())
                .mapToDouble(Map.Entry::getValue)
                .sum();
    }
}
