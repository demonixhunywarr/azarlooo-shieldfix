package azarlooo.shieldfix;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ShieldFix implements ClientModInitializer {
    private static final String ID = "azarlooos_shieldfix";
    /** Vanilla shields start blocking after 5 ticks (0.25 s). */
    private static final int BLOCK_DELAY = 5;

    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(ID, "ready_bar"), this::drawBar);
    }

    private void drawBar(GuiGraphics graphics, DeltaTracker delta) {
        Minecraft client = Minecraft.getInstance();
        LocalPlayer player = client.player;
        if (player == null || client.options.hideGui) return;

        ItemStack shield = player.getOffhandItem().is(Items.SHIELD) ? player.getOffhandItem() : player.getMainHandItem();
        if (!shield.is(Items.SHIELD)) return;

        int color;
        int filled;
        if (player.getCooldowns().isOnCooldown(shield)) {
            color = 0xFFFF4040; // red: disabled (for example by an axe)
            filled = 20;
        } else if (player.isUsingItem() && player.getUseItem().is(Items.SHIELD)) {
            int ticks = Math.min(player.getTicksUsingItem(), BLOCK_DELAY);
            color = ticks >= BLOCK_DELAY ? 0xFF40E0FF : 0xFFFFD040; // blue: blocking, yellow: raising
            filled = 20 * ticks / BLOCK_DELAY;
        } else {
            return;
        }

        // Draw around (0, 0), then move under the crosshair and scale to the chosen size.
        float scale = Math.clamp(ShieldFixConfig.MANAGER.getConfig().barSize, 50, 300) / 100.0F;
        graphics.pose().pushMatrix();
        graphics.pose().translate(graphics.guiWidth() / 2.0F, graphics.guiHeight() / 2.0F + 12);
        graphics.pose().scale(scale, scale);
        graphics.fill(-11, -1, 11, 4, 0x90000000);
        graphics.fill(-10, 0, -10 + filled, 3, color);
        graphics.pose().popMatrix();
    }
}
