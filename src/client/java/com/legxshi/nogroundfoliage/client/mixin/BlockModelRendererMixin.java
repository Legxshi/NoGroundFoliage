package com.legxshi.nogroundfoliage.client.mixin;

import com.legxshi.nogroundfoliage.client.Foliage;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(BlockBehaviour.BlockStateBase.class)
public class BlockModelRendererMixin {

    @Inject(
            method = "getRenderShape",
            at = @At("HEAD"),
            cancellable = true
    )
    private void hideHiddenPlants(CallbackInfoReturnable<RenderShape> cir) {
        if (!Foliage.BLOCKS.contains(((BlockState) (Object) this).getBlock())) return;

        cir.setReturnValue(RenderShape.INVISIBLE);
    }
}