
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.articpolardev.hurtcraftadditions.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import com.articpolardev.hurtcraftadditions.item.PrimalShardofPainItem;
import com.articpolardev.hurtcraftadditions.item.MechanicalShardofPainItem;
import com.articpolardev.hurtcraftadditions.item.HurtboundHeartItem;
import com.articpolardev.hurtcraftadditions.item.ArcaneShardofPainItem;
import com.articpolardev.hurtcraftadditions.HurtcraftAdditionsMod;

public class HurtcraftAdditionsModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, HurtcraftAdditionsMod.MODID);
	public static final RegistryObject<Item> MECHANICAL_SHARDOF_PAIN = REGISTRY.register("mechanical_shardofpain", () -> new MechanicalShardofPainItem());
	public static final RegistryObject<Item> HURTBOUND_HEART = REGISTRY.register("hurtbound_heart", () -> new HurtboundHeartItem());
	public static final RegistryObject<Item> ARCANE_SHARDOF_PAIN = REGISTRY.register("arcane_shardofpain", () -> new ArcaneShardofPainItem());
	public static final RegistryObject<Item> PRIMAL_SHARDOF_PAIN = REGISTRY.register("primal_shardofpain", () -> new PrimalShardofPainItem());
}
