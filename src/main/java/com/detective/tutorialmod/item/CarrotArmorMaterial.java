package com.detective.tutorialmod.item;

import com.detective.tutorialmod.Tutorialmod;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Map;

import static net.minecraft.registry.tag.ItemTags.REPAIRS_GOLD_ARMOR;

public class CarrotArmorMaterial {
    public static final int BASE_DURABILITY = 200;
    public static final RegistryKey<EquipmentAsset> Carrot_ARMOR_MATERIAL_KEY = RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(Tutorialmod.MOD_ID, "carrot"));
    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    EquipmentType.HELMET, 5,
                    EquipmentType.CHESTPLATE, 10,
                    EquipmentType.LEGGINGS, 8,
                    EquipmentType.BOOTS, 5
            ),
            22,//附魔性
            SoundEvents.ITEM_ARMOR_EQUIP_GOLD,
            4.5F,//
            0.0F,//
            REPAIRS_GOLD_ARMOR,
            Carrot_ARMOR_MATERIAL_KEY
    );

    public static void initialize(){


    }
}
