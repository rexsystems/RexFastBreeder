package cc.rexsystems.rexfastbreeder.utils;

import org.bukkit.ChatColor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ColorUtils {

    private static final Pattern HEX_AMPERSAND = Pattern.compile("&#([A-Fa-f0-9]{6})");
    private static final Pattern HEX_PLAIN = Pattern.compile("(?<!&)#([A-Fa-f0-9]{6})");

    private ColorUtils() {
    }

    /**
     * Supports legacy {@code &} codes, {@code &#RRGGBB}, and plain {@code #RRGGBB}.
     */
    public static String colorize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        text = applyHex(text, HEX_AMPERSAND);
        text = applyHex(text, HEX_PLAIN);
        return ChatColor.translateAlternateColorCodes('&', text);
    }

    private static String applyHex(String text, Pattern pattern) {
        Matcher matcher = pattern.matcher(text);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            String hex = matcher.group(1);
            StringBuilder replacement = new StringBuilder("§x");
            for (char c : hex.toCharArray()) {
                replacement.append('§').append(c);
            }
            matcher.appendReplacement(out, Matcher.quoteReplacement(replacement.toString()));
        }
        matcher.appendTail(out);
        return out.toString();
    }
}
