package pl.ultrafastplace;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import pl.ultrafastplace.mixin.MinecraftClientAccessor;

public class UltraFastPlaceClient implements ClientModInitializer {
    public static boolean enabled = true;
    // 0 = fastest client-side repeat; higher values add a delay.
    public static int delayTicks = 0;

    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        Config.load();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ultrafastplace.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                "category.ultrafastplace"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new FastPlaceScreen());
                }
            }

            // Only adjust the normal client use cooldown while the player is
            // holding the use/place button in-game. The server still controls
            // what it accepts; this does not bypass server-side limits.
            if (enabled && client.player != null && client.world != null
                    && client.currentScreen == null
                    && client.options.useKey.isPressed()) {
                ((MinecraftClientAccessor) client).ultrafastplace$setItemUseCooldown(delayTicks);
            }
        });
    }
}
