/*
    Potion of Caring
    Contributor(s): dannytaylor
    Github: https://github.com/legotaylor/Potion-of-Caring
    Licence: MIT
*/

package dev.dannytaylor.potion_of_caring.util;

import net.minecraft.resources.Identifier;

public record Data(String id, String name) {
	public Identifier idOf(String path) {
		return Identifier.fromNamespaceAndPath(this.id(), path);
	}
}
