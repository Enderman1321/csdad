package nopush.n2;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NoPushClient implements ClientModInitializer {
    private static final Logger LOG = LoggerFactory.getLogger("nopush_n_2_");

    @Override
    public void onInitializeClient() {
        NoPushConfig.load();
        LOG.info("[nopush_n_2_] mod załadowany (v4), włączony: {}", NoPushConfig.isEnabled());

        // Komenda na czacie: ]start nopush  -> otwiera okno z przyciskiem włącz/wyłącz
        ClientSendMessageEvents.ALLOW_CHAT.register(message -> {
            String m = message.trim().toLowerCase();
            if (m.equals("]start nopush")) {
                MinecraftClient client = MinecraftClient.getInstance();
                client.execute(() -> client.setScreen(new NoPushScreen()));
                return false; // nie wysyłaj tej wiadomości na czat
            }
            return true;
        });

        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) ->
                client.execute(() -> {
                    if (client.player != null) {
                        client.player.sendMessage(Text.literal(
                                "[no-push n_2_ v4] mod załadowany. Wpisz ]start nopush, aby włączyć/wyłączyć."), false);
                    }
                }));
    }
}
