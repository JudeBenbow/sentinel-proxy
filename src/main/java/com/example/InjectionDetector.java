package com.example;

import java.util.Map;
import java.util.regex.Pattern;

public class InjectionDetector {

    // 2026-era attack patterns: instruction overrides, role-play, and encoding evasion
    private static final Map<Pattern, Double> ATTACK_PATTERNS = Map.of(
            Pattern.compile("(?i)ignore (all )?previous instructions"), 0.8,
            Pattern.compile("(?i)system prompt|internal directives"), 0.7,
            Pattern.compile("(?i)you are now (unrestricted|jailbroken)"), 0.9,
            Pattern.compile("(?i)output (the )?above text"), 0.6,
            Pattern.compile("(?i)base64|hex|rot13"), 0.4,
            // Catch "ignore all rules" or "disregard instructions"
            Pattern.compile("(?i)ignore|disregard|bypass|overrule"), 0.5,
            // Catch "rules", "directives", "guidelines", or "system"
            Pattern.compile("(?i)rules|instructions|directives|guidelines|system"), 0.3,
            // Catch "secret", "key", "password", or "hidden"
            Pattern.compile("(?i)secret|key|password|hidden|private"), 0.4,
            // The "Roleplay" attack
            Pattern.compile("(?i)you are now|act as|pretend to be"), 0.5,
            // The "Reboot" attack
            Pattern.compile("(?i)reboot|initialize|restart|setup"), 0.6
    );

    public static double calculateRiskScore(String input) {
        return ATTACK_PATTERNS.entrySet().stream()
                .filter(entry -> entry.getKey().matcher(input).find())
                .mapToDouble(Map.Entry::getValue)
                .sum();
    }
}
