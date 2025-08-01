package com.detective.tutorialmod.item;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class CarrotMagic extends Item {
    public CarrotMagic(Settings settings){
        super(settings);
    }
    /*
    @Override
    public  ActionResult use(World world, PlayerEntity user,Hand hand){

        if (world.isClient) {
            return ActionResult.PASS;
        }
        if (getTargetBlockPos(user)!=null){
            world.removeBlock(getTargetBlockPos(user),true);
            return  ActionResult.SUCCESS;
        }
        return  ActionResult.FAIL;
    }

    */

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        World world = user.getWorld();
        if (world.isClient) {
            return ActionResult.PASS;
        }
        BlockPos pos = entity.getBlockPos();
        // Spawn the lightning bolt.
        LightningEntity lightningBolt = new LightningEntity(EntityType.LIGHTNING_BOLT, world);
        lightningBolt.setPosition(Vec3d.of(pos));
        world.spawnEntity(lightningBolt);
        if(stack.isDamageable()){
            stack.damage(1,user,LivingEntity.getSlotForHand(hand));
        }
        return ActionResult.SUCCESS;
    }



}
