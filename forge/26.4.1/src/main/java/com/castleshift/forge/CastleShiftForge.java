package com.castleshift.forge;

import com.castleshift.CastleShift;
import com.castleshift.config.ConfigLoader;
import com.castleshift.world.placement.ConfigurableSpreadStructurePlacement;
import com.castleshift.world.processor.RoofMaterialProcessor;
import com.castleshift.world.processor.StairMaterialProcessor;
import com.castleshift.world.processor.WallMaterialProcessor;
import com.castleshift.world.processor.WallWeatheringProcessor;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.DeferredRegister;

// MC 26.2+: BuiltInRegistries.STRUCTURE_PROCESSOR is now Registry<MapCodec<? extends StructureProcessor>>.
// Use DeferredRegister on the mod event bus (not direct Registry.register in the constructor,
// which would fail with IllegalStateException on frozen registry). MC 26.3 removed
// StructurePlacementType, so the placement registry holds the MapCodec directly.
@Mod(CastleShift.MOD_ID)
public class CastleShiftForge {
    @SuppressWarnings("unused")
    public static final DeferredRegister<MapCodec<? extends StructureProcessor>> PROCESSOR_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, CastleShift.MOD_ID);

    @SuppressWarnings("unused")
    public static final DeferredRegister<MapCodec<? extends StructurePlacement>> PLACEMENT_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PLACEMENT, CastleShift.MOD_ID);

    static {
        PROCESSOR_TYPES.register("roof_material", () -> RoofMaterialProcessor.CODEC);
        PROCESSOR_TYPES.register("wall_material", () -> WallMaterialProcessor.CODEC);
        PROCESSOR_TYPES.register("stair_material", () -> StairMaterialProcessor.CODEC);
        PROCESSOR_TYPES.register("wall_weathering", () -> WallWeatheringProcessor.CODEC);
        PLACEMENT_TYPES.register("configurable_spread", () -> ConfigurableSpreadStructurePlacement.CODEC);
    }

    @SuppressWarnings("removal")
    public CastleShiftForge(FMLJavaModLoadingContext context) {
        PROCESSOR_TYPES.register(context.getModBusGroup());
        PLACEMENT_TYPES.register(context.getModBusGroup());
        // Common init runs on both client and dedicated server, and finishes long before worldgen,
        // so a hand-edited config file is respected even if the config screen is never opened.
        ConfigLoader.loadAndApply(FMLPaths.CONFIGDIR.get().resolve(ConfigLoader.CONFIG_FILE_NAME));
        CastleShift.init();

        // Keep client-only classes (Minecraft/Screen/ConfigScreenHandler) off the dedicated server.
        if (FMLEnvironment.dist.isClient()) {
            CastleShiftForgeClient.init(context);
        }
    }
}
