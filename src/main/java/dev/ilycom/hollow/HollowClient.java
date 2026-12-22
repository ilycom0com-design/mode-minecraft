package dev.ilycom.hollow;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.RenderLayer;

public class HollowClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        EntityRendererRegistry.register(HollowMod.HOLLOW, HollowRenderer::new);
    }

    static class HollowModel extends EntityModel<LivingEntityRenderState> {
        private final ModelPart root, body, head, leftArm, rightArm, leftLeg, rightLeg;
        HollowModel(ModelPart root) {
            super(root); this.root = root;
            body=root.getChild("body"); head=root.getChild("head");
            leftArm=root.getChild("left_arm"); rightArm=root.getChild("right_arm");
            leftLeg=root.getChild("left_leg"); rightLeg=root.getChild("right_leg");
        }
        static TexturedModelData getTexturedModelData() {
            ModelData d=new ModelData(); ModelPartBuilder b=ModelPartBuilder.create();
            var r=d.getRoot();
            r.addChild("body", b.uv(0,0).cuboid(-5,-1,-2,10,15,4), ModelTransform.pivot(0,5,0));
            r.addChild("head", b.uv(0,20).cuboid(-4,-8,-3,8,8,6), ModelTransform.pivot(0,5,0));
            r.addChild("left_arm", b.uv(28,0).cuboid(-2,-1,-2,3,15,3), ModelTransform.pivot(6,6,0));
            r.addChild("right_arm", b.uv(28,0).cuboid(-1,-1,-2,3,15,3), ModelTransform.pivot(-6,6,0));
            r.addChild("left_leg", b.uv(40,0).cuboid(-2,0,-2,4,15,4), ModelTransform.pivot(3,19,0));
            r.addChild("right_leg", b.uv(40,0).cuboid(-2,0,-2,4,15,4), ModelTransform.pivot(-3,19,0));
            return TexturedModelData.of(d,64,64);
        }
        @Override public void setAngles(LivingEntityRenderState s) {
            head.yaw=s.relativeHeadYaw * 0.017453292f;
            head.pitch=s.pitch * 0.017453292f;
            float swing=(float)Math.sin(s.age*0.16f)*0.12f;
            leftArm.pitch=-0.22f+swing; rightArm.pitch=-0.22f-swing;
            leftLeg.pitch=(float)Math.sin(s.age*0.12f)*0.08f;
            rightLeg.pitch=-leftLeg.pitch;
            body.roll=(float)Math.sin(s.age*0.07f)*0.025f;
        }
    }

    static class HollowRenderer extends MobEntityRenderer<HollowEntity, LivingEntityRenderState, HollowModel> {
        HollowRenderer(EntityRendererFactory.Context ctx) { super(ctx,new HollowModel(HollowModel.getTexturedModelData().createModel()),0.55f); }
        @Override public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
        @Override public Identifier getTexture(LivingEntityRenderState state) { return Identifier.of("minecraft","textures/entity/enderman/enderman.png"); }
    }
}
