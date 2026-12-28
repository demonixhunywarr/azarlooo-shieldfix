package azarlooo.shieldfix.mixin;

import net.minecraft.world.item.component.BlocksAttacks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Shields block on the same tick they are raised (vanilla waits 5 ticks). Applies to every player. */
@Mixin(BlocksAttacks.class)
public class BlocksAttacksMixin {
    @Inject(method = "blockDelayTicks", at = @At("HEAD"), cancellable = true)
    private void shieldfix$noDelay(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(0);
    }
}
