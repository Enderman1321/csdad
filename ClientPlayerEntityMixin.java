package nopush.n2.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import nopush.n2.NoPushConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Blokuje wypychanie gracza z bloków (gdy mod jest włączony).
 */
@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
    @Inject(method = "pushOutOfBlocks", at = @At("HEAD"), cancellable = true)
    private void nopush$cancelBlockPush(double x, double z, CallbackInfo ci) {
        if (NoPushConfig.isEnabled()) {
            ci.cancel();
        }
    }
}
