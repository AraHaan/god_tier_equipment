package com.vexamoonlight.god_tier_equipment.block;

import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class ScarletiteBlock extends Block {
	public ScarletiteBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(BlockSoundSets.NETHERITE_BLOCK).strength(1f, 10f));
	}
}