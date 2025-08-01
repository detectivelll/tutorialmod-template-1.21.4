package com.detective.tutorialmod.item;


import com.detective.tutorialmod.block.ModBlocks;
import com.detective.tutorialmod.effect.ModEffect;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.recipe.Ingredient;
//import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.function.Function;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.Registries;
//import  com.detective.tutorialmod.item.CarrotArmorMaterial;
//import static net.minecraft.registry.Registries;

public class ModItems{


     //注册基本食物
     public  static final Item FriedEgg = ModItems.register("fried_egg",Item::new, new Item.Settings().food(new FoodComponent(4,4.2f,false)));
     //public static final Item Salt = ModItems.register("salt",Item::new,new Item.Settings());
     //public static final Item HumanMeat = ModItems.register("human_meat",Item::new,new Item.Settings().food(new FoodComponent(7,5.6f,false)));
     //注册BloodStone
     public static final Item BloodStone = ModItems.register("blood_stone",Item::new,new Item.Settings());
     //注册金胡萝卜工具
     public static final ToolMaterial GOLDEN_CARROT_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL,2461,12.0f,4.0f,30, ItemTags.REPAIRS_GOLD_ARMOR);
     public static  final Item GoldenCarrotSword = ModItems.register("golden_carrot_sword",
             settings -> new PickaxeItem(GOLDEN_CARROT_MATERIAL,4.0f,-2.2f,settings),
             new Item.Settings());
     //注册自定义创造模式物品栏
     public static final RegistryKey<ItemGroup> CUSTOM_ITEM_GROUP_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of("tutorialmod", "item_group"));
     public static final ItemGroup CUSTOM_ITEM_GROUP = FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.GoldenCarrotSword)).displayName(Text.translatable("itemGroup.tutorialmod")).build();



    //注册盔甲
    public static final Item CARROT_HELMET = register("carrot_helmet",
            settings -> new ArmorItem(CarrotArmorMaterial.INSTANCE, EquipmentType.HELMET, settings),
            new Item.Settings().maxDamage(EquipmentType.HELMET.getMaxDamage(CarrotArmorMaterial.BASE_DURABILITY))
    );
    public static final Item CARROT_CHESTPLATE = register("carrot_chestplate",
            settings -> new ArmorItem(CarrotArmorMaterial.INSTANCE, EquipmentType.CHESTPLATE, settings),
            new Item.Settings().maxDamage(EquipmentType.CHESTPLATE.getMaxDamage(CarrotArmorMaterial.BASE_DURABILITY))
    );

    public static final Item CARROT_LEGGINGS = register(
            "carrot_leggings",
            settings -> new ArmorItem(CarrotArmorMaterial.INSTANCE, EquipmentType.LEGGINGS, settings),
            new Item.Settings().maxDamage(EquipmentType.LEGGINGS.getMaxDamage(CarrotArmorMaterial.BASE_DURABILITY))
    );

    public static final Item CARROT_BOOTS = register(
            "carrot_boots",
            settings -> new ArmorItem(CarrotArmorMaterial.INSTANCE, EquipmentType.BOOTS, settings),
            new Item.Settings().maxDamage(EquipmentType.BOOTS.getMaxDamage(CarrotArmorMaterial.BASE_DURABILITY))
    );
    //注册魔法棒
    public static final Item STICK = register("stick",CarrotMagic::new,new CarrotMagic.Settings().maxCount(1).maxDamage(1000));
    //注册怒涛疾风法杖
    public static final Item WAVEWIND = register("wave_wind",WindItem::new,new Item.Settings().maxCount(1).maxDamage(2000));
    //注册毒苹果
    public static final ConsumableComponent ELEMENT_COPPONENT = ConsumableComponents.food().consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance(ModEffect.ELEMENT, 6 * 20, 0), 1.0f)).build();
    public static final FoodComponent ELEMENT_FOOD_COMPONENT = new FoodComponent.Builder().alwaysEdible().build();
    public static final Item ELEMENTAPPLE = register("element_apple",Item::new,new Item.Settings().food(ELEMENT_FOOD_COMPONENT,ELEMENT_COPPONENT));






    public static Item register(String name,Function<Item.Settings,Item> itemFactory,Item.Settings settings){
         RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM,Identifier.of("tutorialmod",name));
         //create itemKey
         Item item = itemFactory.apply(settings.registryKey(itemKey));
         //create item instance
         Registry.register(Registries.ITEM,itemKey,item);

         //register
         return item;

     }
     public static void addToTab(Item item,RegistryKey<ItemGroup> itemGroupName){
         /*ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)//Minecraft original itemGroupsIngredients
                 .register((itemGroup) -> itemGroup.add(item));
          */
         ItemGroupEvents.modifyEntriesEvent(itemGroupName)//Minecraft original itemGroups
                 .register((itemGroup) -> itemGroup.add(item));

     }

    public static void initialize(){
        Registry.register(Registries.ITEM_GROUP, CUSTOM_ITEM_GROUP_KEY, CUSTOM_ITEM_GROUP);
        //addToTab(Salt,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(FriedEgg,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(BloodStone,ModItems.CUSTOM_ITEM_GROUP_KEY);
        //addToTab(HumanMeat,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(GoldenCarrotSword,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(CARROT_HELMET,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(CARROT_CHESTPLATE,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(CARROT_LEGGINGS,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(CARROT_BOOTS,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(STICK,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(ModBlocks.CARROT_BLOCK.asItem(), ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(WAVEWIND,ModItems.CUSTOM_ITEM_GROUP_KEY);
        addToTab(ELEMENTAPPLE,ModItems.CUSTOM_ITEM_GROUP_KEY);
        //ItemGroupEvents.modifyEntriesEvent(ModItems.CUSTOM_ITEM_GROUP_KEY).register((itemGroup) -> {
        //    itemGroup.add(ModBlocks.CARROT_BLOCK.asItem());
    }

}
