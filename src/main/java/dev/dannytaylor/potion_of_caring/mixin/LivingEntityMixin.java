/*
    Potion of Caring
    Contributor(s): dannytaylor
    Github: https://github.com/legotaylor/Potion-of-Caring
    Licence: MIT
*/

package dev.dannytaylor.potion_of_caring.mixin;

import dev.dannytaylor.potion_of_caring.registry.MobEffectRegistry;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
	@Shadow public abstract boolean hasEffect(Holder<MobEffect> effect);

	@Inject(method = "canAttack", at = @At("HEAD"), cancellable = true)
	private void caring$canAttack(LivingEntity target, CallbackInfoReturnable<Boolean> cir) {
		// Prevent mobs from targeting, we take over pathing in the effect itself.
		// Also prevents most entities from attacking.
		if (this.hasEffect(MobEffectRegistry.caring)) cir.setReturnValue(false);
	}
}
