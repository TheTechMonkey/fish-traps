package com.tech_monkey.fishtraps.client;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.WritableRegistry;

import com.tech_monkey.fishtraps.registry.ModScreenHandlers;
import com.tech_monkey.fishtraps.screen.FishTrapScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;

public class FishTrapsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
                ModScreenHandlers.FISH_TRAP, FishTrapScreen::new);
    }
}
