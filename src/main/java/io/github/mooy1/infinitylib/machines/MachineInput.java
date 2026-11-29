package io.github.mooy1.infinitylib.machines;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.inventory.ItemStack;

final class MachineInput {

    final List<Integer> indices = new ArrayList<>(2);
    int amount;

    MachineInput(ItemStack item, int index) {
        add(item, index);
    }

    MachineInput add(ItemStack item, int index) {
        indices.add(index);
        amount += item.getAmount();
        return this;
    }

}
