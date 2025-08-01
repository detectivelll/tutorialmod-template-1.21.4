package com.detective.tutorialmod.effect;

import com.detective.tutorialmod.Tutorialmod;
import net.fabricmc.api.ModInitializer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModEffect{
    //public static final RegistryEntry<StatusEffect> WATER =
    //        Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of("tutorialmod", "water"), new WaterEffect());
    public static RegistryEntry<StatusEffect> register(String name,StatusEffect status_effect){
        return Registry.registerReference(Registries.STATUS_EFFECT,Identifier.of(Tutorialmod.MOD_ID,name),status_effect);
    }

    public static final RegistryEntry<StatusEffect> WATER =register("water",new WaterEffect());
    public static final RegistryEntry<StatusEffect> ELEMENT = register("element",new ElementEffect());

    public static void initialize(){

    }

}
