/*
    Potion of Caring
    Contributor(s): dannytaylor
    Github: https://github.com/legotaylor/Potion-of-Caring
    Licence: MIT
*/

package dev.dannytaylor.potion_of_caring.registry;

import dev.dannytaylor.potion_of_caring.PotionOfCaring;
import dev.dannytaylor.potion_of_caring.registry.mob_effects.CaringEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class MobEffectRegistry {
	public static Holder<MobEffect> caring = register("caring", new CaringEffect(MobEffectCategory.BENEFICIAL, 9021858)
		.addAttributeModifier(Attributes.ATTACK_DAMAGE, PotionOfCaring.idOf("effect.caring"), -1.0F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
		.addAttributeModifier(Attributes.ATTACK_KNOCKBACK, PotionOfCaring.idOf("effect.caring"), -1.0F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
	);

	public static void onInitialize() {
	}

	public static Holder<MobEffect> register(String path, MobEffect mobEffect) {
		return register(PotionOfCaring.idOf(path), mobEffect);
	}

	public static Holder<MobEffect> register(Identifier identifier, MobEffect mobEffect) {
		return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, identifier, mobEffect);
	}
}
