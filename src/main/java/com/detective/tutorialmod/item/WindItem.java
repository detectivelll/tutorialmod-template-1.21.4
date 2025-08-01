package com.detective.tutorialmod.item;

import com.detective.tutorialmod.entity.WaveWindEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.WindChargeEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WindItem extends Item{
    public WindItem(Settings settings){
        super(settings);
    }
    public static float MAGICPOWER = 1.5f;
    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand){
        if (world.isClient()) {return ActionResult.PASS;}
        ItemStack itemStack = user.getStackInHand(hand);
        if (world instanceof ServerWorld serverWorld) {
            ProjectileEntity.spawnWithVelocity((world2, shooter, stack) -> new WaveWindEntity(user, world, user.getPos().getX(), user.getEyePos().getY(), user.getPos().getZ()), serverWorld, itemStack, user, 0.0F, MAGICPOWER, 1.0F);
        }
        world.playSound((PlayerEntity)null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_WIND_CHARGE_THROW, SoundCategory.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));


        itemStack.damage(1,user,LivingEntity.getSlotForHand(hand));
        return ActionResult.SUCCESS;

    }


}
