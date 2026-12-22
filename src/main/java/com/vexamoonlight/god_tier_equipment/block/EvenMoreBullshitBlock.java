package com.vexamoonlight.god_tier_equipment.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class EvenMoreBullshitBlock extends Block {
	public EvenMoreBullshitBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.COPPER).strength(0.2f, 10f));
	}
}