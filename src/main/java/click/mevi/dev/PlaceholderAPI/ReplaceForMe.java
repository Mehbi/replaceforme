package click.mevi.dev.PlaceholderAPI;

import click.mevi.dev.PlaceholderAPI.api.objects.Placeholder;
import click.mevi.dev.PlaceholderAPI.api.objects.PlaceholderContext;
import click.mevi.dev.PlaceholderAPI.api.objects.PlaceholderManager;

public class ReplaceForMe {

    private static final ReplaceForMe INSTANCE = new ReplaceForMe();
    private final PlaceholderManager placeholderManager = new PlaceholderManager();

    private ReplaceForMe() {}

    public static ReplaceForMe getInstance() {
        return INSTANCE;
    }

    public String parseText(String text, PlaceholderContext context) {
        return placeholderManager.parse(text, context);
    }

    public void registerPlaceholder(Placeholder placeholder) {
        placeholderManager.register(placeholder);
    }
}
