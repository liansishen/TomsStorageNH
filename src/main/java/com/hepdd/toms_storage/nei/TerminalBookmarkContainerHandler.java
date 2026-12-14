package com.hepdd.toms_storage.nei;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;

import com.hepdd.toms_storage.ModNetwork;
import com.hepdd.toms_storage.StoredItemStack;
import com.hepdd.toms_storage.gui.ContainerStorageTerminal;
import com.hepdd.toms_storage.network.PacketTerminalAction;

import codechicken.nei.api.IBookmarkContainerHandler;

public class TerminalBookmarkContainerHandler implements IBookmarkContainerHandler {

    @Override
    public List<ItemStack> getStorageStacks(GuiContainer gui) {
        List<ItemStack> result = new ArrayList<>();
        if (!(gui.inventorySlots instanceof ContainerStorageTerminal)) return result;
        for (StoredItemStack stored : ((ContainerStorageTerminal) gui.inventorySlots).clientStacks) {
            ItemStack actual = stored.getActualStack();
            if (actual != null && actual.stackSize > 0) {
                result.add(actual);
            }
        }
        return result;
    }

    @Override
    public void pullBookmarkItemsFromContainer(GuiContainer gui, ArrayList<ItemStack> items) {
        for (ItemStack item : items) {
            if (item != null && item.stackSize > 0) {
                ModNetwork.channel.sendToServer(PacketTerminalAction.pullAmount(item, item.stackSize));
            }
        }
    }
}
