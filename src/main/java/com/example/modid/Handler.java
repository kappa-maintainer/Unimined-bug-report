package com.example.modid;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class Handler implements IItemHandlerModifiable {
    private final ItemStack[] stacks = new ItemStack[] { ItemStack.EMPTY };

    @Override
    public void setStackInSlot(int slot, ItemStack stack) {
        this.stacks[slot] = stack;
    }

    @Override
    public int getSlots() {
        return this.stacks.length;
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return this.stacks[slot];
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        return stack;
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        return ItemStack.EMPTY;
    }

    @Override
    public int getSlotLimit(int slot) {
        return 64;
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return true;
    }
}
