
package com.articpolardev.hurtcraftadditions.item;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;

import java.util.List;

public class MechanicalShardofPainItem extends Item {
	public MechanicalShardofPainItem() {
		super(new Item.Properties().tab(CreativeModeTab.TAB_MATERIALS).stacksTo(1).fireResistant().rarity(Rarity.EPIC));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}

	@Override
	public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
    	super.appendHoverText(itemstack, world, list, flag);

    	list.add(Component.translatable("item.hurtcraft_additions.mechanical_shardofpain.desc1"));
    	list.add(Component.translatable("item.hurtcraft_additions.mechanical_shardofpain.desc2"));
    	list.add(Component.translatable("item.hurtcraft_additions.mechanical_shardofpain.desc3"));
    	list.add(Component.translatable("item.hurtcraft_additions.mechanical_shardofpain.desc4"));
	}

}
