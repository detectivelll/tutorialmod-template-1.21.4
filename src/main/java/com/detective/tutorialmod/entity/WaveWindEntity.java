package com.detective.tutorialmod.entity;

import com.detective.tutorialmod.Tutorialmod;
import com.detective.tutorialmod.effect.ModEffect;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.AbstractWindChargeEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.WindChargeItem;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.explosion.AdvancedExplosionBehavior;
import net.minecraft.world.explosion.ExplosionBehavior;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Function;

public class WaveWindEntity extends AbstractWindChargeEntity {
    //复制自WindChargeEntity.class
    private static final ExplosionBehavior EXPLOSION_BEHAVIOR;
    private static final float EXPLOSION_POWER = 1.2F;
    private static final float MAX_RENDER_DISTANCE_WHEN_NEWLY_SPAWNED;
    private int deflectCooldown = 5;
    public WaveWindEntity(EntityType<? extends AbstractWindChargeEntity> type, World world) {
        super(type, world);
    }
    public WaveWindEntity(PlayerEntity player, World world, double x, double y, double z) {
        super(EntityType.WIND_CHARGE, world, player, x, y, z);
    }





    public static void summonLighting(Vec3d pos,World world){
        LightningEntity lightningBolt = new LightningEntity(EntityType.LIGHTNING_BOLT, world);
        lightningBolt.setPosition(pos);
        world.spawnEntity(lightningBolt);
    }

    @Override
    public void tick() {
        if (!this.getWorld().isClient && this.getBlockY() > this.getWorld().getTopYInclusive() + 30) {
            this.createExplosion(this.getPos());
            summonLighting(this.getPos(),this.getWorld());
            //Vec3d pos = this.getPos();
            //LightningEntity lightningBolt = new LightningEntity(EntityType.LIGHTNING_BOLT, this.getWorld());
            //lightningBolt.setPosition(pos);
            //this.getWorld().spawnEntity(lightningBolt);
            this.discard();
        } else {
            super.tick();
        }
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient) {
            summonLighting(this.getPos(),this.getWorld());
            if(hitResult instanceof EntityHitResult entityHitResult){
                Entity hitEntity = entityHitResult.getEntity();
                if(hitEntity instanceof LivingEntity livingHitEntity){
                    var effect = new StatusEffectInstance(ModEffect.WATER,5*20,1,true,true,true);
                    livingHitEntity.addStatusEffect(effect);
                }
            }
            this.discard();
        }
    }
    @Override
    protected void onBlockHit(BlockHitResult blockHitResult) {
        super.onBlockHit(blockHitResult);
        if (!this.getWorld().isClient) {
            Vec3i vec3i = blockHitResult.getSide().getVector();
            Vec3d vec3d = Vec3d.of(vec3i).multiply((double)0.25F, (double)0.25F, (double)0.25F);
            Vec3d vec3d2 = blockHitResult.getPos().add(vec3d);
            this.createExplosion(vec3d2);
            summonLighting(this.getPos(),this.getWorld());
            this.discard();
        }
    }



    public boolean deflect(ProjectileDeflection deflection, @Nullable Entity deflector, @Nullable Entity owner, boolean fromAttack) {
        return this.deflectCooldown > 0 ? false : super.deflect(deflection, deflector, owner, fromAttack);
    }
    protected void createExplosion(Vec3d pos) {
        this.getWorld().createExplosion(this, (DamageSource)null, EXPLOSION_BEHAVIOR, pos.getX(), pos.getY(), pos.getZ(), 1.2F, false, World.ExplosionSourceType.TRIGGER, ParticleTypes.GUST_EMITTER_SMALL, ParticleTypes.GUST_EMITTER_LARGE, SoundEvents.ENTITY_WIND_CHARGE_WIND_BURST);
    }
    public boolean shouldRender(double distance) {
        return this.age < 2 && distance < (double)MAX_RENDER_DISTANCE_WHEN_NEWLY_SPAWNED ? false : super.shouldRender(distance);
    }
    static {
        EXPLOSION_BEHAVIOR = new AdvancedExplosionBehavior(true, false, Optional.of(1.22F), Registries.BLOCK.getOptional(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS).map(Function.identity()));
        MAX_RENDER_DISTANCE_WHEN_NEWLY_SPAWNED = MathHelper.square(3.5F);
    }

}
