package com.vexamoonlight.god_tier_equipment.block;

import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class SomeMoreBullshitBlock extends Block {
	public SomeMoreBullshitBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(BlockSoundSets.COPPER).strength(0.2f, 10f));
	}
}