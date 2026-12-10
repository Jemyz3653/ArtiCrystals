package studio.detemkur.articrystals.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import studio.detemkur.articrystals.ArtiCrystals;

public final class ArtiCrystalsClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        MenuScreens.register((net.minecraft.core.WritableRegistry<MenuScreens.ScreenConstructor<?,?>>) net.minecraft.client.core.registries.BuiltInClientRegistries.MENU_SCREEN, ArtiCrystals.SYNTHESIS_MENU, SynthesisScreen::new);
    }
}
