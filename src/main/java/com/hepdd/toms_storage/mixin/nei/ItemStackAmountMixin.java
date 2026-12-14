package com.hepdd.toms_storage.mixin.nei;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.hepdd.toms_storage.StoredItemStack;
import com.hepdd.toms_storage.gui.ContainerStorageTerminal;
import com.hepdd.toms_storage.nei.AutoCraftPreviewInventory;

import codechicken.nei.ItemStackAmount;

@Mixin(value = ItemStackAmount.class, remap = false)
public abstract class ItemStackAmountMixin {

    @Inject(
        method = "of(Lnet/minecraft/client/gui/inventory/GuiContainer;)Lcodechicken/nei/ItemStackAmount;",
        at = @At("RETURN"))
    private static void tomsstorage$countTerminal(GuiContainer gui, CallbackInfoReturnable<ItemStackAmount> cir) {
        if (!(gui.inventorySlots instanceof ContainerStorageTerminal)) return;
        ItemStackAmount inventory = cir.getReturnValue();
        ContainerStorageTerminal container = (ContainerStorageTerminal) gui.inventorySlots;
        AutoCraftPreviewInventory preview = container.getAutoCraftPreview();
        if (preview.isActive()) {
            inventory.clear();
            for (ItemStack stack : preview.getPlayerStacks(gui.mc.thePlayer.inventory)) {
                inventory.add(stack);
            }
        }
        for (StoredItemStack stack : AutoCraftPreviewInventory.getStacks(container)) {
            ItemStack actual = stack.getActualStack();
            if (actual != null && actual.stackSize > 0) {
                inventory.add(actual);
            }
        }
    }
}
