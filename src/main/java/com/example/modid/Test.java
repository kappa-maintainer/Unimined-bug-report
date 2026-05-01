package com.example.modid;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;

public final class Test {

    public ItemStack handlerCall(Handler handler) {
        return handler.getStackInSlot(0);
    }

    public ItemStack itemHandlerCall(IItemHandler handler) {
        return handler.getStackInSlot(0);
    }

    public ItemStack inventoryCall(Inventory inventory) {
        return inventory.getStackInSlot(0);
    }

    public ItemStack inventoryIfaceCall(IInventory inventory) {
        return inventory.getStackInSlot(0);
    }

    public ItemStack trigger() {
        return handlerCall(new Inventory());
    }

    public ItemStack trigger2() {
        return itemHandlerCall(new Inventory());
    }

    public ItemStack trigger3() {
        return inventoryCall(new Inventory());
    }

    public ItemStack trigger4() {
        return inventoryIfaceCall(new Inventory());
    }
}
