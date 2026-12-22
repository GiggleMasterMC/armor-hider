package de.zannagh.armorhider.server;

import de.zannagh.armorhider.ArmorHider;
import de.zannagh.armorhider.configuration.ConfigurationProvider;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class ServerConfigFileProvider implements ConfigurationProvider<ServerConfiguration> {
    private final Path file;
    private ServerConfiguration CURRENT = new ServerConfiguration();

    public ServerConfigFileProvider(Path file) {
        this.file = file;
        CURRENT = load();
        applyPendingForceHideArmor();
    }

    @Override
    public ServerConfiguration load() {
        ServerConfiguration configuration = new ServerConfiguration();
        try {
            if (Files.exists(file)) {
                try (Reader r = Files.newBufferedReader(file)) {
                    configuration = ServerConfiguration.deserialize(r);
                }
            } else {
                save(configuration);
                ArmorHider.LOGGER.info("Setup new server config due to missing file.");
            }
        } catch (IOException | RuntimeException e) {
            // RuntimeException covers a corrupt/hand-edited file: ServerConfiguration.deserialize throws
            // com.google.gson.JsonSyntaxException, which is unchecked and would otherwise propagate out
            // of the constructor and crash config load. Recover to a fresh default and rewrite it, matching
            // the paper-side ServerConfigStorage.load().
            ArmorHider.LOGGER.error("Server config load failed", e);
            configuration = new ServerConfiguration();
            configuration.setHasChangedFromSerializedContent();
        }
        if (configuration.hasChangedFromSerializedContent()) {
            save(configuration);
        }
        return configuration;
    }

    @Override
    public void save(ServerConfiguration currentValue) {
        setValue(currentValue);
        saveCurrent();
    }

    @Override
    public void saveCurrent() {
        writeCurrent();
    }

    private boolean writeCurrent() {
        try {
            Files.createDirectories(file.getParent());
            try (Writer w = Files.newBufferedWriter(file)) {
                ArmorHider.GSON.toJson(CURRENT, ServerConfiguration.class, w);
                ArmorHider.LOGGER.debug("Saved server config.");
            }
            return true;
        } catch (Exception e) {
            ArmorHider.LOGGER.error("Server config save failed", e);
            return false;
        }
    }

    private void applyPendingForceHideArmor() {
        // Read the latest world config first so the previous server can still save player settings at shutdown
        Path request = file.resolveSibling("armor-hider.force-hide-on-start");
        if (!Files.isRegularFile(request)) {
            return;
        }
        CURRENT.serverWideSettings.forceHideArmor = true;
        if (writeCurrent()) {
            try {
                Files.delete(request);
                ArmorHider.LOGGER.info("Enabled forced armor hiding from the pending startup rule");
            } catch (IOException e) {
                ArmorHider.LOGGER.warn("Could not remove the pending armor rule at {}", request, e);
            }
        }
    }

    @Override
    public ServerConfiguration getValue() {
        return CURRENT;
    }

    @Override
    public void setValue(ServerConfiguration newValue) {
        CURRENT = newValue;
    }

    @Override
    public ServerConfiguration getDefault() {
        return new ServerConfiguration();
    }
}
