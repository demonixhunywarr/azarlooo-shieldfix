package azarlooo.shieldfix.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Draws a first-person shield lower so it covers less of the screen. Visual only. */
@Mixin(ItemInHandRenderer.class)
public class ItemInHandRendererMixin {
    @Inject(method = "renderArmWithItem", at = @At("HEAD"))
    private void shieldfix$lower(AbstractClientPlayer player, float partialTick, float pitch, InteractionHand hand,
                                 float swing, ItemStack stack, float equip, PoseStack pose,
                                 SubmitNodeCollector collector, int light, CallbackInfo ci) {
        if (stack.is(Items.SHIELD)) {
            pose.pushPose();
            pose.translate(0.0F, -0.2F, 0.0F);
        }
    }

    @Inject(method = "renderArmWithItem", at = @At("RETURN"))
    private void shieldfix$restore(AbstractClientPlayer player, float partialTick, float pitch, InteractionHand hand,
                                   float swing, ItemStack stack, float equip, PoseStack pose,
                                   SubmitNodeCollector collector, int light, CallbackInfo ci) {
        if (stack.is(Items.SHIELD)) {
            pose.popPose();
        }
    }
}
