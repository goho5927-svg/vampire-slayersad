package com.example.vampirehelper;

import net.minecraft.ChatFormatting;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class VampireSlayerFeature {

    private static final Pattern BOSS_HP_PATTERN =
            Pattern.compile("Riftstalker Bloodfiend.*?([0-9,]+)/([0-9,]+)❤");

    public static final Set<UUID> HIGHLIGHTED_ICHORS = new HashSet<>();

    private String alertText = "";
    private int alertColor = 0xFFFFFFFF;
    private int alertTicks = 0;

    public void onClientTick(Minecraft mc) {
        if (mc.level == null || mc.player == null) return;

        if (alertTicks > 0) {
            alertTicks--;
        }

        HIGHLIGHTED_ICHORS.clear();

        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof ArmorStand stand) || !stand.hasCustomName()) continue;

            Component customName = stand.getCustomName();
            if (customName == null) continue;

            String cleanName = ChatFormatting.stripFormatting(customName.getString());
            if (cleanName == null) continue;

            // 1. Detect Boss & Steak Stake Threshold (<= 20% HP)
            if (cleanName.contains("Riftstalker Bloodfiend")) {
                checkSteakThreshold(cleanName);
            }

            // 2. Detect Boss Mechanics
            if (cleanName.contains("TWINCLAWS")) {
                triggerAlert("TWINCLAWS! USE HEALING / ICE!", 0xFFFF5555, 20);
            } else if (cleanName.contains("MANIA")) {
                triggerAlert("MANIA! STAY IN GREEN RING!", 0xFF55FF55, 20);
            } else if (cleanName.contains("SPRING")) {
                triggerAlert("SPRING! JUMP!", 0xFFFFFF55, 15);
            }

            // 3. Detect Blood Ichor & Flag for Glowing Outline
            if (cleanName.contains("Blood Ichor")) {
                HIGHLIGHTED_ICHORS.add(stand.getUUID());
                triggerAlert("BREAK BLOOD ICHOR!", 0xFFAA0000, 10);
            }
        }
    }

    private void checkSteakThreshold(String cleanName) {
        Matcher matcher = BOSS_HP_PATTERN.matcher(cleanName);
        if (matcher.find()) {
            try {
                double currentHp = Double.parseDouble(matcher.group(1).replace(",", ""));
                double maxHp = Double.parseDouble(matcher.group(2).replace(",", ""));
                if (maxHp > 0 && (currentHp / maxHp) <= 0.20) {
                    triggerAlert("STEAK STAKE NOW! (<20% HP)", 0xFFFFAA00, 5);
                }
            } catch (NumberFormatException ignored) {
            }
        }
    }

    public void onGameMessage(Component message, boolean overlay) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        String clean = ChatFormatting.stripFormatting(message.getString());
        if (clean != null && clean.contains("Blood Ichor") && clean.contains("spawned")) {
            mc.player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 0.5F);
        }
    }

    private void triggerAlert(String text, int argbColor, int durationTicks) {
        this.alertText = text;
        this.alertColor = argbColor;
        this.alertTicks = durationTicks;
    }

    public void onHudRender(GuiGraphics graphics, DeltaTracker deltaTracker) {
        if (alertTicks <= 0 || alertText.isEmpty()) return;

        Minecraft mc = Minecraft.getInstance();
        Font font = mc.font;

        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();

        graphics.pose().pushMatrix();
        float scale = 2.2F;
        graphics.pose().scale(scale, scale);

        int x = (int) ((screenWidth / 2.0F) / scale) - (font.width(alertText) / 2);
        int y = (int) ((screenHeight / 2.0F) / scale) - 35;

        graphics.drawString(font, alertText, x, y, alertColor, true);
        graphics.pose().popMatrix();
    }
}
