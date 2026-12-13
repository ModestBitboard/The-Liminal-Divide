package ca.bitboard.the_liminal_divide;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import javax.annotation.Nullable;
import java.util.List;

@Mod(TheLiminalDivideMod.MODID)
public class TheLiminalDivideMod {
    public static final String MODID = "the_liminal_divide";

    // Registries
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, MODID);
    public static final DeferredRegister<PaintingVariant> PAINTINGS = DeferredRegister.create(ForgeRegistries.PAINTING_VARIANTS, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Paintings
    public static final RegistryObject<PaintingVariant> DIVIDE = PAINTINGS.register("divide", () -> new PaintingVariant(32, 32));
    public static final RegistryObject<PaintingVariant> POOLS = PAINTINGS.register("pools", () -> new PaintingVariant(32, 32));
    public static final RegistryObject<PaintingVariant> INFESTATION = PAINTINGS.register("infestation", () -> new PaintingVariant(32, 32));
    public static final RegistryObject<PaintingVariant> KITT = PAINTINGS.register("kitt", () -> new PaintingVariant(48, 48));
    public static final RegistryObject<PaintingVariant> BLOT = PAINTINGS.register("blot", () -> new PaintingVariant(48, 48));


    // Sound Events for Music Discs
    public static final RegistryObject<SoundEvent> FOUND_FOOTAGE_SOUND = registerSound("music_disc.found_footage");
    public static final RegistryObject<SoundEvent> YOURE_DONE_SOUND = registerSound("music_disc.youre_done");
    public static final RegistryObject<SoundEvent> COMPLEX_SOUND = registerSound("music_disc.complex");
    public static final RegistryObject<SoundEvent> SIX_FORTY_SEVEN_SOUND = registerSound("music_disc.six_forty_seven");
    public static final RegistryObject<SoundEvent> DEEPER_WALLS_SOUND = registerSound("music_disc.deeper_walls");
    public static final RegistryObject<SoundEvent> BURNING_MEMORY_SOUND = registerSound("music_disc.burning_memory");
    public static final RegistryObject<SoundEvent> WORLD_ON_FIRE_SOUND = registerSound("music_disc.world_on_fire");
    public static final RegistryObject<SoundEvent> LOOPING_THE_ROOMS_SOUND = registerSound("music_disc.looping_the_rooms");
    public static final RegistryObject<SoundEvent> RADIO_MIX_SOUND = registerSound("music_disc.radio_mix");

    // Music Disc Items
    public static final RegistryObject<Item> DISC_FOUND_FOOTAGE = ITEMS.register("music_disc_found_footage",
            () -> new RecordItem(1, FOUND_FOOTAGE_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 11081));
    public static final RegistryObject<Item> DISC_COMPLEX = ITEMS.register("music_disc_complex",
            () -> new RecordItem(2, COMPLEX_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 7322));
    public static final RegistryObject<Item> DISC_YOURE_DONE = ITEMS.register("music_disc_youre_done",
            () -> new RecordItem(3, YOURE_DONE_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 3099));
    public static final RegistryObject<Item> DISC_DEEPER_WALLS = ITEMS.register("music_disc_deeper_walls",
            () -> new RecordItem(4, DEEPER_WALLS_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 5544));
    public static final RegistryObject<Item> DISC_SIX_FORTY_SEVEN = ITEMS.register("music_disc_six_forty_seven",
            () -> new RecordItem(5, SIX_FORTY_SEVEN_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 2441));
    public static final RegistryObject<Item> DISC_BURNING_MEMORY = ITEMS.register("music_disc_burning_memory",
            () -> new RecordItem(6, BURNING_MEMORY_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 4249));
    public static final RegistryObject<Item> DISC_WORLD_ON_FIRE = ITEMS.register("music_disc_world_on_fire",
            () -> new RecordItem(7, WORLD_ON_FIRE_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 3687));
    public static final RegistryObject<Item> DISC_LOOPING_THE_ROOMS = ITEMS.register("music_disc_looping_the_rooms",
            () -> new RecordItem(8, LOOPING_THE_ROOMS_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 2685));
    public static final RegistryObject<Item> DISC_RADIO_MIX = ITEMS.register("music_disc_radio_mix",
            () -> new RecordItem(9, RADIO_MIX_SOUND, new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 72000));

    // Other items
    public static final RegistryObject<Item> TAB_ICON = ITEMS.register("tab_icon",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> BLANK_MUSIC_DISC = ITEMS.register("blank_music_disc",
            () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));

    public static final RegistryObject<Item> DIRTY_MUSIC_DISC = ITEMS.register("dirty_music_disc",
            () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)) {
                @Override
                public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
                    ItemStack heldStack = player.getItemInHand(hand);

                    if (!level.isClientSide && level instanceof ServerLevel serverLevel) {
                        // Roll loot table
                        ResourceLocation tableId = ResourceLocation.fromNamespaceAndPath(MODID, "gameplay/dirty_music_disc");
                        LootTable lootTable = serverLevel.getServer().getLootData().getLootTable(tableId);
                        LootParams params = new LootParams.Builder(serverLevel)
                                .withParameter(LootContextParams.ORIGIN, player.position())
                                .withParameter(LootContextParams.THIS_ENTITY, player)
                                .create(LootContextParamSets.GIFT);

                        List<ItemStack> drops = lootTable.getRandomItems(params);

                        // Consume 1 Dirty Music Disc (unless in Creative Mode)
                        if (!player.getAbilities().instabuild) {
                            heldStack.shrink(1);
                        }

                        // Give the rolled disc to the player, or drop it if their inventory is full
                        for (ItemStack drop : drops) {
                            if (heldStack.isEmpty()) {
                                player.setItemInHand(hand, drop);
                            } else if (!player.getInventory().add(drop)) {
                                player.drop(drop, false);
                            }
                        }

                        // Play a brush sound
                        level.playSound(null, player.blockPosition(), SoundEvents.BRUSH_GENERIC, SoundSource.PLAYERS, 1.0F, 1.1F);
                    }

                    return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
                }

                @Override
                public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("item.the_liminal_divide.dirty_music_disc.tooltip")
                            .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
                }
            });

    // Blocks
    public static final RegistryObject<Block> PRESENT = BLOCKS.register("present",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .strength(1.0F, 6.0F)
                    .sound(SoundType.WOOL)
                    .noOcclusion()) {

            @Override
            public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
                    level.playSound(null, pos, SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundSource.BLOCKS, 1.0F, 1.0F);
                    serverLevel.sendParticles(
                            new BlockParticleOption(ParticleTypes.BLOCK, state),
                            pos.getX() + 0.5, pos.getY() + 1.5, pos.getZ() + 0.5,
                            250, 2.5, 1.5, 2.5, 0.15
                    );
                    serverLevel.sendParticles(
                            ParticleTypes.TOTEM_OF_UNDYING,
                            pos.getX() + 0.5, pos.getY() + 1.5, pos.getZ() + 0.5,
                            100, 2.5, 1.5, 2.5, 0.1
                    );
                    serverLevel.setBlock(
                            pos,
                            GOLDEN_WALLPAPER_TROPHY.get().defaultBlockState(),
                            Block.UPDATE_ALL
                    );
                }
                return InteractionResult.sidedSuccess(level.isClientSide());
            }
    });

    public static final RegistryObject<Block> GOLDEN_WALLPAPER_TROPHY = BLOCKS.register("golden_wallpaper_trophy",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 4)) {

                @Override
                public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
                        level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.0F, 1.2F);
                        serverLevel.sendParticles(ParticleTypes.WAX_ON,
                                pos.getX() + 0.5, pos.getY() + 0.6, pos.getZ() + 0.5,
                                25, 0.5, 0.5, 0.5, 0.05);

                        player.displayClientMessage(
                                Component.translatable("block.the_liminal_divide.golden_wallpaper_trophy.interact")
                                        .withStyle(ChatFormatting.GOLD), true);
                    }
                    return InteractionResult.sidedSuccess(level.isClientSide());
                }
            });

    public static final RegistryObject<Item> PRESENT_ITEM = ITEMS.register("present",
            () -> new BlockItem(PRESENT.get(), new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("block.the_liminal_divide.present.tooltip")
                            .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
                }
            });

    public static final RegistryObject<Item> GOLDEN_WALLPAPER_TROPHY_ITEM = ITEMS.register("golden_wallpaper_trophy",
            () -> new BlockItem(GOLDEN_WALLPAPER_TROPHY.get(), new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    // Creative Mode Tab
    public static final RegistryObject<CreativeModeTab> LIMINAL_DIVIDE_TAB = CREATIVE_MODE_TABS.register("liminal_divide_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.the_liminal_divide"))
                    .icon(() -> TAB_ICON.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(PRESENT_ITEM.get());
                        output.accept(BLANK_MUSIC_DISC.get());
                        output.accept(DIRTY_MUSIC_DISC.get());
                        output.accept(DISC_FOUND_FOOTAGE.get());
                        output.accept(DISC_COMPLEX.get());
                        output.accept(DISC_YOURE_DONE.get());
                        output.accept(DISC_DEEPER_WALLS.get());
                        output.accept(DISC_SIX_FORTY_SEVEN.get());
                        output.accept(DISC_BURNING_MEMORY.get());
                        output.accept(DISC_WORLD_ON_FIRE.get());
                        output.accept(DISC_LOOPING_THE_ROOMS.get());
                        output.accept(DISC_RADIO_MIX.get());
                    }).build());

    private static RegistryObject<SoundEvent> registerSound(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(MODID, name)));
    }

    public TheLiminalDivideMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        ITEMS.register(modEventBus);
        BLOCKS.register(modEventBus);
        SOUND_EVENTS.register(modEventBus);
        PAINTINGS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
