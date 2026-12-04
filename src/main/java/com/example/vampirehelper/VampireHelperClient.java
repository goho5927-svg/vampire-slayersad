package com.example.vampirehelper;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class VampireHelperClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        VampireSlayerFeature feature = new VampireSlayerFeature();

        ClientTickEvents.END_CLIENT_TICK.register(feature::onClientTick);
        ClientReceiveMessageEvents.GAME.register(feature::onGameMessage);
        HudRenderCallback.EVENT.register(feature::onHudRender);
    }
}
