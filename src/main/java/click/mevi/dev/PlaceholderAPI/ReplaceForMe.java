package click.mevi.dev.PlaceholderAPI;

import click.mevi.dev.PlaceholderAPI.api.objects.Placeholder;
import click.mevi.dev.PlaceholderAPI.api.objects.PlaceholderContext;
import click.mevi.dev.PlaceholderAPI.api.objects.PlaceholderManager;

public class ReplaceForMe {
    public static ReplaceForMe getInstance() {
        return new ReplaceForMe();
    }

    private static PlaceholderManager placeholderManager;

    public static void main(String[] args) {
        placeholderManager = new PlaceholderManager();
    }

    public String parseText(String text, PlaceholderContext context) {
        return placeholderManager.parse(text, context);
    }
    public void registerPlaceholder(Placeholder placeholder) {
        placeholderManager.register(placeholder);
    }
}
