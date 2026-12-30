package fr.marthym.entity;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import com.terraformersmc.terraform.boat.api.item.TerraformBoatItemHelper;
import fr.marthym.Ethernal;
import fr.marthym.blocks.ModBlocks;
import net.lcc.sollib.core.Identifier;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import static fr.marthym.Ethernal.MOD_ID;

public class ModBoats {
    public static final ResourceLocation LUMINOUS_BOAT_ID =
            Identifier.of(MOD_ID, "luminous");
    public static final ResourceLocation LUMINOUS_BOAT_ITEM_ID =
            Identifier.of(MOD_ID, "luminous_boat");
    public static final ResourceLocation LUMINOUS_CHEST_BOAT_ITEM_ID =
            Identifier.of(MOD_ID, "luminous_chest_boat");

    public static final ResourceKey<TerraformBoatType> LUMINOUS_BOAT_KEY =
            TerraformBoatTypeRegistry.createKey(LUMINOUS_BOAT_ID);

    public static final Item LUMINOUS_BOAT =
            TerraformBoatItemHelper.registerBoatItem(LUMINOUS_BOAT_ITEM_ID, LUMINOUS_BOAT_KEY, false);
    public static final Item LUMINOUS_CHEST_BOAT =
            TerraformBoatItemHelper.registerBoatItem(LUMINOUS_CHEST_BOAT_ITEM_ID, LUMINOUS_BOAT_KEY, true);

    public static final ResourceLocation BERYL_BOAT_ID =
            Identifier.of(MOD_ID, "beryl");
    public static final ResourceLocation BERYL_BOAT_ITEM_ID =
            Identifier.of(MOD_ID, "beryl_boat");
    public static final ResourceLocation BERYL_CHEST_BOAT_ITEM_ID =
            Identifier.of(MOD_ID, "beryl_chest_boat");

    public static final ResourceKey<TerraformBoatType> BERYL_BOAT_KEY =
            TerraformBoatTypeRegistry.createKey(BERYL_BOAT_ID);

    public static final Item BERYL_BOAT =
            TerraformBoatItemHelper.registerBoatItem(BERYL_BOAT_ITEM_ID, BERYL_BOAT_KEY, false);
    public static final Item BERYL_CHEST_BOAT =
            TerraformBoatItemHelper.registerBoatItem(BERYL_CHEST_BOAT_ITEM_ID, BERYL_BOAT_KEY, true);

    public static final ResourceLocation ULUSTRA_BOAT_ID =
            Identifier.of(MOD_ID,  "ulustra");
    public static final ResourceLocation ULUSTRA_BOAT_ITEM_ID =
            Identifier.of(MOD_ID,  "ulustra_boat");
    public static final ResourceLocation ULUSTRA_CHEST_BOAT_ITEM_ID =
            Identifier.of(MOD_ID, "ulustra_chest_boat");

    public static final ResourceKey<TerraformBoatType> ULUSTRA_BOAT_KEY =
            TerraformBoatTypeRegistry.createKey(ULUSTRA_BOAT_ID);

    public static final Item ULUSTRA_BOAT =
            TerraformBoatItemHelper.registerBoatItem(ULUSTRA_BOAT_ITEM_ID, ULUSTRA_BOAT_KEY, false);
    public static final Item ULUSTRA_CHEST_BOAT =
            TerraformBoatItemHelper.registerBoatItem(ULUSTRA_CHEST_BOAT_ITEM_ID, ULUSTRA_BOAT_KEY, true);

    public static void registerBoats() {
        registerBoatType(
                LUMINOUS_BOAT_KEY,
                LUMINOUS_BOAT,
                LUMINOUS_CHEST_BOAT,
                ModBlocks.LUMINOUS.getPlanks().get().asItem()
        );
        registerBoatType(
                BERYL_BOAT_KEY,
                BERYL_BOAT,
                BERYL_CHEST_BOAT,
                ModBlocks.BERYL.getPlanks().get().asItem()
        );
        registerBoatType(
                ULUSTRA_BOAT_KEY,
                ULUSTRA_BOAT,
                ULUSTRA_CHEST_BOAT,
                ModBlocks.ULUSTRA.getPlanks().get().asItem()
        );
    }

    private static void registerBoatType(
            ResourceKey<TerraformBoatType> key,
            Item boatItem,
            Item chestBoatItem,
            Item planksItem
    ) {
        TerraformBoatType boatType = new TerraformBoatType.Builder()
                .item(boatItem)
                .chestItem(chestBoatItem)
                .planks(planksItem)
                .build();

        Registry.register(TerraformBoatTypeRegistry.INSTANCE, key, boatType);
    }
}