/*
    Potion of Caring
    Contributor(s): dannytaylor
    Github: https://github.com/legotaylor/Potion-of-Caring
    Licence: MIT
*/

package dev.dannytaylor.potion_of_caring.registry;

import dev.dannytaylor.potion_of_caring.PotionOfCaring;
import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;

public class PotionRegistry {
	public static final Holder.Reference<Potion> caring;
	public static final Holder.Reference<Potion> longCaring;
	public static final Holder.Reference<Potion> strongCaring;

	public static void onInitialize() {
		FabricPotionBrewingBuilder.BUILD.register((builder) -> {
			builder.addMix(Potions.POISON, Items.ROSE_BUSH, caring);
			builder.addMix(Potions.SLOWNESS, Items.ROSE_BUSH, caring);

			builder.addMix(caring, Items.REDSTONE, longCaring);
			builder.addMix(Potions.LONG_POISON, Items.ROSE_BUSH, longCaring);
			builder.addMix(Potions.LONG_SLOWNESS, Items.ROSE_BUSH, longCaring);

			builder.addMix(caring, Items.GLOWSTONE_DUST, strongCaring);
			builder.addMix(Potions.STRONG_POISON, Items.ROSE_BUSH, strongCaring);
			builder.addMix(Potions.STRONG_SLOWNESS, Items.ROSE_BUSH, strongCaring);
		});
	}

	public static Holder.Reference<Potion> register(String path, Potion mobEffect) {
		return register(PotionOfCaring.idOf(path), mobEffect);
	}

	public static Holder.Reference<Potion> register(Identifier identifier, Potion potion) {
		return Registry.registerForHolder(BuiltInRegistries.POTION, identifier, potion);
	}

	static {
		caring = register("caring", new Potion("caring", new MobEffectInstance(MobEffectRegistry.caring, 900)));
		longCaring = register("long_caring", new Potion("caring", new MobEffectInstance(MobEffectRegistry.caring, 1800)));
		strongCaring = register("strong_caring", new Potion("caring", new MobEffectInstance(MobEffectRegistry.caring, 432, 1)));
	}
}
