package click.mevi.dev.PlaceholderAPI.api.objects;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PlaceholderManager {
    private final Map<String, Placeholder> placeholders = new HashMap<>();

    public void register(Placeholder placeholder) {
        placeholders.put(placeholder.identifier(), placeholder);
    }

    public String parse(String text, PlaceholderContext context) {
        Pattern pattern = Pattern.compile("\\{([^}]+)}");
        Matcher matcher = pattern.matcher(text);

        StringBuilder builder = new StringBuilder();

        while (matcher.find()) {
            String identifier = matcher.group(1);

            Placeholder placeholder = placeholders.get(identifier);

            String replacement = placeholder == null
                    ? matcher.group()
                    : placeholder.resolve(context);

            matcher.appendReplacement(
                    builder,
                    Matcher.quoteReplacement(replacement)
            );
        }

        matcher.appendTail(builder);

        return builder.toString();
    }
}
