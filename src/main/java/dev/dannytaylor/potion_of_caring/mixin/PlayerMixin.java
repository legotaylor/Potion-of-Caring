/*
    Potion of Caring
    Contributor(s): dannytaylor
    Github: https://github.com/legotaylor/Potion-of-Caring
    Licence: MIT
*/

package dev.dannytaylor.potion_of_caring.mixin;

import dev.dannytaylor.potion_of_caring.registry.MobEffectRegistry;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin extends Avatar {
	protected PlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
		super(type, level);
	}

	@Inject(method = "cannotAttack", at = @At("HEAD"), cancellable = true)
	private void caring$cannotAttack(Entity entity, CallbackInfoReturnable<Boolean> cir) {
		if (this.hasEffect(MobEffectRegistry.caring)) cir.setReturnValue(true);
	}
}
