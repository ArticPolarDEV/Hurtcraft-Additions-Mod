
package com.articpolardev.hurtcraftadditions.item;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.network.chat.Component;

import java.util.List;

import com.articpolardev.hurtcraftadditions.procedures.HurtboundHeartProcedureProcedure;

public class HurtboundHeartItem extends Item {
	public HurtboundHeartItem() {
		super(new Item.Properties().tab(CreativeModeTab.TAB_MATERIALS).stacksTo(1).fireResistant().rarity(Rarity.EPIC).food((new FoodProperties.Builder()).nutrition(100).saturationMod(100f).alwaysEat()

				.build()));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}

	@Override
	public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
    	super.appendHoverText(itemstack, world, list, flag);

    	list.add(Component.translatable("item.hurtcraft_additions.hurtbound_heart.desc1"));
    	list.add(Component.translatable("item.hurtcraft_additions.hurtbound_heart.desc2"));
    	list.add(Component.translatable("item.hurtcraft_additions.hurtbound_heart.desc3"));
    	list.add(Component.translatable("item.hurtcraft_additions.hurtbound_heart.desc4"));
	}


	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
    	ItemStack retval = super.finishUsingItem(itemstack, world, entity);
    	double x = entity.getX();
    	double y = entity.getY();
    	double z = entity.getZ();

    	HurtboundHeartProcedureProcedure.execute(world, x, y, z, entity);
    	return retval;
	}

	@Override
	public int getUseDuration(ItemStack stack) {
    	return 300; // 15 segundos
	}
}
