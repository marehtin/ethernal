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

    public static final Item LUMINOUS_BOAT = TerraformBoatItemHelper.registerBoatItem(
            Identifier.of(MOD_ID, "luminous_boat"), LUMINOUS_BOAT_KEY, false);
    public static final Item LUMINOUS_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(
            Identifier.of(MOD_ID, "luminous_chest_boat"), LUMINOUS_BOAT_KEY, true);

    public static void register(){
    }
}
