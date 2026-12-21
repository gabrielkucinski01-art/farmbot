package pl.farmbot;

import net.fabricmc.api.ClientModInitializer;

public class FarmBotClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FarmBot.init();
    }
}
