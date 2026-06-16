package click.mevi.dev.PlaceholderAPI.api.objects;

public interface Placeholder {
    String identifier();
    String resolve(PlaceholderContext context);
}
