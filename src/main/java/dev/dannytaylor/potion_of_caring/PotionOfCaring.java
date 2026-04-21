/*
    Potion of Caring
    Contributor(s): dannytaylor
    Github: https://github.com/legotaylor/Potion-of-Caring
    Licence: MIT
*/

package dev.dannytaylor.potion_of_caring;

import dev.dannytaylor.potion_of_caring.registry.PotionOfCaringRegistries;
import dev.dannytaylor.potion_of_caring.util.Data;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class PotionOfCaring implements ModInitializer {
	public static final Data data = new Data("potion_of_caring", "Potion of Caring");

	public static Identifier idOf(String path) {
		return data.idOf(path);
	}

	@Override
	public void onInitialize() {
		PotionOfCaringRegistries.onInitialize();
	}
}
