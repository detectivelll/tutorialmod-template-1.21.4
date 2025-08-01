package com.detective.tutorialmod.effect;

import com.detective.tutorialmod.Tutorialmod;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;

public class ElementEffect extends StatusEffect {

    public static final RegistryKey<DamageType> ELEMENT_DAMAGE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, Identifier.of(Tutorialmod.MOD_ID, "element"));

    public ElementEffect(){
        super(StatusEffectCategory.HARMFUL, 0xe9b8b3);
    }
    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        //applies the effect every tick
        return true;
    }
    @Override
    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
        DamageSource damageSource = new DamageSource(world.getRegistryManager().getOrThrow(RegistryKeys.DAMAGE_TYPE).getEntry(ELEMENT_DAMAGE.getValue()).get());
        entity.damage(world,damageSource,0.1f+0.1f*amplifier);
        return super.applyUpdateEffect(world, entity, amplifier);
    }
}
