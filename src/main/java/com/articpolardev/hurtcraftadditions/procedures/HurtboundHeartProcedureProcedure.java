package com.articpolardev.hurtcraftadditions.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;

public class HurtboundHeartProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    	if (entity == null) return;

    	if (world instanceof ServerLevel level) {
        	CommandSourceStack source = new CommandSourceStack(
            	CommandSource.NULL,
            	new Vec3(x, y, z),
            	Vec2.ZERO,
            	level,
            	4,
            	entity.getName().getString(),
            	Component.literal(""),
            	level.getServer(),
            	entity
        	).withSuppressedOutput();

        	level.getServer().getCommands().performPrefixedCommand(
            	source,
            	"gamemode creative " + entity.getName().getString()
        	);
    	}
	}
}
