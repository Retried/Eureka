package org.valkyrienskies.eureka.forge.services;

import kotlin.jvm.functions.Function0;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.NotNull;
import org.valkyrienskies.eureka.services.EurekaPlatformHelper;

public class EurekaPlatformHelperForge implements EurekaPlatformHelper {
    @NotNull
    @Override
    public CreativeModeTab createCreativeTab(
            @NotNull final ResourceLocation id,
            @NotNull final Function0<ItemStack> stack
    ) {
        return new CreativeModeTab(id.toString()) {
            @Override
            public ItemStack makeIcon() {
                return stack.invoke();
            }

            @Override
            public Component getDisplayName() {
                return Component.translatable(
                    "itemGroup." + String.format("%s.%s", id.getNamespace(), id.getPath()));
            }
        };
    }

    @Override
    public boolean isModLoaded(@NotNull final String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public int fluidTint(@NotNull final Fluid fluid) {
        return IClientFluidTypeExtensions.of(fluid).getTintColor() & 0xFFFFFF;
    }
}
