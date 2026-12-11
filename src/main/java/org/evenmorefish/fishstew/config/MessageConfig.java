package org.evenmorefish.fishstew.config;

import org.bukkit.entity.Player;
import org.evenmorefish.fishstew.FishStewPlugin;
import org.jspecify.annotations.NonNull;
import uk.firedev.daisylib.config.UpdatableConfig;
import uk.firedev.daisylib.messages.message.Message;
import uk.firedev.daisylib.messages.message.SingleMessage;

public class MessageConfig extends UpdatableConfig {

    private static MessageConfig INSTANCE = null;

    public MessageConfig() {
        super("messages.yml", "messages.yml", FishStewPlugin.getInstance());
    }

    public void init() {
        if (INSTANCE != null) {
            throw new UnsupportedOperationException(getClass().getSimpleName() + " has already been assigned!");
        }
        INSTANCE = this;
    }

    public static @NonNull MessageConfig getInstance() {
        if (INSTANCE == null) {
            throw new UnsupportedOperationException(MessageConfig.class.getSimpleName() + " has not been assigned!");
        }
        return INSTANCE;
    }

    public @NonNull SingleMessage getPrefix() {
        return super.getMessage("prefix", "<gray>[FishStew]</gray> ").toSingleMessage();
    }

    public @NonNull Message<?, ?> getReloaded() {
        return getMessage("reloaded", "{prefix}<white>Successfully reloaded the plugin.");
    }

    public @NonNull Message<?, ?> getStewReceived() {
        return getMessage("stew-received", "{prefix}<white>You have been given a fish stew.");
    }

    public @NonNull Message<?, ?> getStewGiven(@NonNull Player target) {
        return getMessage("stew-given", "{prefix}<white>You have given {target} a fish stew.")
            .replace("{target}", target.name());
    }

    public @NonNull Message<?, ?> getNotEnoughPlayers() {
        return getMessage("not-enough-players", "{prefix}<white>There are not enough players online to start the competition.");
    }

    public @NonNull Message<?, ?> getCompetitionActive() {
        return getMessage("competition-active", "{prefix}<white>A competition is already active! Please wait until it is over.");
    }

    public @NonNull Message<?, ?> getStewInvalid() {
        return getMessage("stew-invalid", "{prefix}<white>This fish stew is no longer valid.");
    }

    @Override
    public @NonNull Message<?, ?> getMessage(@NonNull String path, @NonNull Object def) {
        return super.getMessage(path, def).replace("{prefix}", getPrefix());
    }

    @Override
    public @NonNull Settings getUpdateSettings() {
        return new Settings();
    }

    @Override
    public @NonNull String versionKey() {
        return "version";
    }

}
