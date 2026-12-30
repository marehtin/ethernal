package fr.marthym.items;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import com.terraformersmc.terraform.boat.api.item.TerraformBoatItemHelper;
import net.lcc.sollib.core.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import static fr.marthym.Ethernal.MOD_ID;

public class ModItems {

    public static final ResourceLocation LUMINOUS_BOAT_ID = Identifier.of(MOD_ID, "luminous");
    public static final ResourceKey<TerraformBoatType> LUMINOUS_BOAT_KEY =
            TerraformBoatTypeRegistry.createKey(LUMINOUS_BOAT_ID);

    public static final ResourceLocation BERYL_BOAT_ID = Identifier.of(MOD_ID, "beryl");
    public static final ResourceKey<TerraformBoatType> BERYL_BOAT_KEY =
            TerraformBoatTypeRegistry.createKey(BERYL_BOAT_ID);

    public static final ResourceLocation ULUSTRA_BOAT_ID = Identifier.of(MOD_ID, "ulustra");
    public static final ResourceKey<TerraformBoatType> ULUSTRA_BOAT_KEY =
            TerraformBoatTypeRegistry.createKey(ULUSTRA_BOAT_ID);


    public static final Item LUMINOUS_BOAT = TerraformBoatItemHelper.registerBoatItem(
            Identifier.of(MOD_ID, "luminous_boat"), LUMINOUS_BOAT_KEY, false);
    public static final Item LUMINOUS_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(
            Identifier.of(MOD_ID, "luminous_chest_boat"), LUMINOUS_BOAT_KEY, true);

    public static final Item BERYL_BOAT = TerraformBoatItemHelper.registerBoatItem(
            Identifier.of(MOD_ID, "beryl_boat"), BERYL_BOAT_KEY, false);
    public static final Item BERYL_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(
            Identifier.of(MOD_ID, "beryl_chest_boat"), BERYL_BOAT_KEY, true);

    public static final Item ULUSTRA_BOAT = TerraformBoatItemHelper.registerBoatItem(
            Identifier.of(MOD_ID, "ulustra_boat"), ULUSTRA_BOAT_KEY, false);
    public static final Item ULUSTRA_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(
            Identifier.of(MOD_ID, "ulustra_chest_boat"), ULUSTRA_BOAT_KEY, true);

    public static void register(){
    }
}
