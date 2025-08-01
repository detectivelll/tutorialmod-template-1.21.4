package com.detective.tutorialmod.block;

import com.detective.tutorialmod.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.item.property.bool.BooleanProperties;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.function.Function;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.*;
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
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.Registries;
public class ModBlocks extends Block {
    public ModBlocks(Settings settings){
        super(settings);
        setDefaultState(getDefaultState().with(ACTIVATED,false));
        //设置默认状态

    }
    //创建状态
    public static final BooleanProperty ACTIVATED = BooleanProperty.of("activated");
    //注册胡萝卜土
    public static final Block CARROT_BLOCK = register("carrot_block", ModBlocks::new, AbstractBlock.Settings.create().sounds(BlockSoundGroup.GRASS).strength(6.0f).requiresTool(), true);

    //重写父类方法
    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(ACTIVATED);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos,PlayerEntity player, BlockHitResult hit) {
        if (!player.getAbilities().allowModifyWorld) {return ActionResult.PASS;}
        Hand activeHand = player.getActiveHand();
        ItemStack handItem = player.getStackInHand(activeHand);
        if (handItem.getItem() instanceof BlockItem) {return ActionResult.PASS;}
        if (state.get(ACTIVATED)){return ActionResult.PASS;}
        if(handItem.getItem()==ModItems.BloodStone) {
            //boolean activated = state.get(ACTIVATED);
            world.setBlockState(pos, state.with(ACTIVATED, true));
            world.playSound(player, pos, SoundEvents.BLOCK_COMPARATOR_CLICK, SoundCategory.BLOCKS, 1.0F, 1.0F);
            if (!player.isCreative()&&!world.isClient()) {handItem.decrement(1);}
        }
        return ActionResult.SUCCESS;
    }





    private static Block register(String name, Function<AbstractBlock.Settings, Block> blockFactory, AbstractBlock.Settings settings, boolean shouldRegisterItem) {
        RegistryKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.registryKey(blockKey));
        if (shouldRegisterItem) {
            RegistryKey<Item> itemKey = keyOfItem(name);
            BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey));
            Registry.register(Registries.ITEM, itemKey, blockItem);
        }
        return Registry.register(Registries.BLOCK, blockKey, block);
    }
    private static RegistryKey<Block> keyOfBlock(String name) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of("tutorialmod", name));
    }
    private static RegistryKey<Item> keyOfItem(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of("tutorialmod", name));
    }

    public static void initialize() {
    }
}