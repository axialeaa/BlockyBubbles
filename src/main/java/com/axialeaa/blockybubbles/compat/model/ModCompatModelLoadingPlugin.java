package com.axialeaa.blockybubbles.compat.model;

import com.axialeaa.blockybubbles.BlockyBubbles;
import com.axialeaa.blockybubbles.config.BlockyBubblesConfig;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.SingleVariant;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public abstract class ModCompatModelLoadingPlugin implements ModelLoadingPlugin {

	private static final Identifier DOWN = BlockyBubbles.id("block/bubble_column_down");
	private static final Identifier UP = BlockyBubbles.id("block/bubble_column_up");

	public abstract boolean hasInternalBubbleColumn(BlockyBubblesConfig config, BlockState state);

	protected abstract boolean isBubbleColumnDraggingDown(BlockyBubblesConfig config, BlockState state);

	@Override
	public void initialize(Context pluginContext) {
		pluginContext.modifyBlockModelOnLoad().register((model, blockContext) -> {
			BlockyBubblesConfig config = BlockyBubbles.getConfig();
			BlockState state = blockContext.state();

			if (this.hasInternalBubbleColumn(config, state)) {
				Identifier id = this.isBubbleColumnDraggingDown(config, state) ? DOWN : UP;
				BlockStateModel.UnbakedRoot root = new SingleVariant.Unbaked(new Variant(id)).asRoot();

				return new CompositeUnbakedRootBlockStateModel(List.of(model, new InternalBubbleColumnBlockStateModel.UnbakedRoot(root)));
			}

			return model;
		});
	}

}
