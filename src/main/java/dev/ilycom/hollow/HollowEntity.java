package dev.ilycom.hollow;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;

public class HollowEntity extends HostileEntity {
    private int stareTicks;
    public HollowEntity(EntityType<? extends HostileEntity> type, World world) { super(type, world); }

    public static DefaultAttributeContainer.Builder createHollowAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 34.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.23)
            .add(EntityAttributes.ATTACK_DAMAGE, 5.0)
            .add(EntityAttributes.FOLLOW_RANGE, 28.0);
    }

    @Override protected void initGoals() {
        goalSelector.add(1, new MeleeAttackGoal(this, 1.0, false));
        goalSelector.add(6, new WanderAroundFarGoal(this, 0.72));
        goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 18.0f));
        goalSelector.add(8, new LookAroundGoal(this));
        targetSelector.add(1, new net.minecraft.entity.ai.goal.ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override public void tick() {
        super.tick();
        if (!getWorld().isClient && getTarget() instanceof PlayerEntity player) {
            stareTicks++;
            if (stareTicks > 80 && distanceTo(player) < 2.4f) {
                if (age % 50 == 0) player.playSound(SoundEvents.ENTITY_WARDEN_HEARTBEAT, 0.7f, 0.65f);
                if (age % 100 == 0) player.sendMessage(net.minecraft.text.Text.literal("§4Что-то тянется к тебе из темноты."), true);
            }
        } else stareTicks = 0;
    }

    @Override protected net.minecraft.sound.SoundEvent getAmbientSound() { return SoundEvents.ENTITY_ENDERMAN_AMBIENT; }
    @Override protected net.minecraft.sound.SoundEvent getHurtSound(net.minecraft.entity.damage.DamageSource source) { return SoundEvents.ENTITY_WARDEN_HURT; }
    @Override protected net.minecraft.sound.SoundEvent getDeathSound() { return SoundEvents.ENTITY_WARDEN_DEATH; }
}
