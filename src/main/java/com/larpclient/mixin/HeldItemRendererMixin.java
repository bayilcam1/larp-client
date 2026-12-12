package com.larpclient.mixin;

import com.larpclient.LarpClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
    @ModifyVariable(method = "renderFirstPersonItem", at = @At("HEAD"), ordinal = 3, argsOnly = true)
    private float modifyEquipProgress(float equipProgress) {
        if (LarpClient.MODULES != null && LarpClient.MODULES.isEnabled("Old Animations")) {
            return 0.0f;
        }
        return equipProgress;
    }

    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void onRenderFirstPersonItem(
            AbstractClientPlayerEntity player,
            float tickDelta,
            float pitch,
            Hand hand,
            float swingProgress,
            ItemStack item,
            float equipProgress,
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            int light,
            CallbackInfo ci
    ) {
        LarpClient.tickKeybinds();
        if (LarpClient.MODULES == null) {
            return;
        }

        if (LarpClient.MODULES.isEnabled("Viewmodel")) {
            double x = hand == Hand.MAIN_HAND ? LarpClient.MODULES.vmOffsetX : -LarpClient.MODULES.vmOffsetX;
            matrices.translate(x, LarpClient.MODULES.vmOffsetY, LarpClient.MODULES.vmOffsetZ);
            float s = LarpClient.MODULES.vmScale;
            matrices.scale(s, s, s);
        }

        if (LarpClient.MODULES.isEnabled("Old Swing Animations")
                && hand == Hand.MAIN_HAND
                && swingProgress > 0.0f
                && item.getItem() instanceof SwordItem) {
            float dip = MathHelper.sin(swingProgress * (float) Math.PI);
            matrices.translate(0.0D, -0.22D * dip, 0.0D);
            matrices.multiply(Vec3f.POSITIVE_X.getDegreesQuaternion(25.0F * dip));
        }
    }
}
