package com.detective.tutorialmod.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class WaterEffect extends StatusEffect {
    protected WaterEffect() {
        // category: StatusEffectCategory - describes if the effect is helpful (BENEFICIAL), harmful (HARMFUL) or useless (NEUTRAL)
        // color: int - Color is the color assigned to the effect (in RGB)
        super(StatusEffectCategory.HARMFUL, 0xADD8E6);
    }
    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        //applies the effect every tick
        return true;
    }
    @Override
    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
        //if(!entity.getWorld().isClient()){ return false;}
        //entity.damage(world,entity.getDamageSources().drown(),1.0f+amplifier);
        if (entity instanceof PlayerEntity){
            if (entity.getAir()>0){entity.setAir(entity.getAir()-10-5*amplifier);}else{
                entity.damage(world,entity.getDamageSources().drown(),1.0f+amplifier);
            }
        }else{
            entity.damage(world,entity.getDamageSources().drown(),1.0f+amplifier);
        }
        return super.applyUpdateEffect(world, entity, amplifier);
    }

}
