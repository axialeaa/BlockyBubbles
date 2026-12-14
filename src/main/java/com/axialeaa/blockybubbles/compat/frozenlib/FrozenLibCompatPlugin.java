package com.axialeaa.blockybubbles.compat.frozenlib;

import com.axialeaa.blockybubbles.compat.model.ModCompatModelLoadingPlugin;
import com.axialeaa.blockybubbles.config.BlockyBubblesConfig;
import net.frozenblock.lib.block.api.waterlike.WaterLikeBlock;
import net.minecraft.world.level.block.state.BlockState;

public class FrozenLibCompatPlugin extends ModCompatModelLoadingPlugin {

	public static final FrozenLibCompatPlugin INSTANCE = new FrozenLibCompatPlugin();

	@Override
	public boolean hasInternalBubbleColumn(BlockyBubblesConfig config, BlockState state) {
		return !config.isFancy() && config.hasFrozenLibCompat() && WaterLikeBlock.hasBubbleColumn(state);
	}

	@Override
	protected boolean isBubbleColumnDraggingDown(BlockyBubblesConfig config, BlockState state) {
		return WaterLikeBlock.isDraggingDownAsBubbleColumn(state);
	}

}
