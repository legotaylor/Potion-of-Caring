/*
    Potion of Caring
    Contributor(s): dannytaylor
    Github: https://github.com/legotaylor/Potion-of-Caring
    Licence: MIT
*/

package dev.dannytaylor.potion_of_caring.registry.mob_effects;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import org.jspecify.annotations.NonNull;

import java.util.function.BiConsumer;

public class CaringEffect extends MobEffect {
	public CaringEffect(MobEffectCategory category, int color) {
		super(category, color);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
		return true;
	}

	@Override
	public boolean applyEffectTick(@NonNull ServerLevel serverLevel, @NonNull LivingEntity livingEntity, int amplification) {
		if (livingEntity instanceof Mob mob) {
			LivingEntity target = serverLevel.getNearestEntity(LivingEntity.class, TargetingConditions.forNonCombat(), mob, mob.getX(), mob.getY(), mob.getZ(), mob.getBoundingBox().inflate(16.0F * (amplification + 1)));
			if (target != null) mob.getNavigation().moveTo(target, 1.0F);
		}
		return super.applyEffectTick(serverLevel, livingEntity, amplification);
	}

	@Override
	public void addAttributeModifiers(@NonNull AttributeMap attributes, int amplifier) {
		super.addAttributeModifiers(attributes, 0);
	}

	@Override
	public void createModifiers(int amplifier, @NonNull BiConsumer<Holder<Attribute>, AttributeModifier> consumer) {
		super.createModifiers(0, consumer);
	}
}
