package io.github.mooy1.infinitylib.machines;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.inventory.ItemStack;

import io.github.mooy1.infinitylib.common.StackUtils;
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenu;

final class MachineBlockRecipe {

    private final String[] strings;
    private final int[] amounts;
    final ItemStack output;
    private Map<String, MachineInput> lastMatch;

    MachineBlockRecipe(ItemStack output, ItemStack[] input) {
        this.output = output;

        Map<String, Integer> strings = new HashMap<>();
        for (ItemStack item : input) {
            if (item != null && item.getType() != org.bukkit.Material.AIR && !item.getType().name().endsWith("AIR")) {
                String string = StackUtils.getId(item);
                if (string == null) {
                    string = item.getType().name();
                }
                strings.compute(string, (k, v) -> v == null ? item.getAmount() : v + item.getAmount());
            }
        }

        this.strings = strings.keySet().toArray(new String[0]);
        this.amounts = strings.values().stream().mapToInt(i -> i).toArray();
    }

    boolean check(Map<String, MachineInput> map) {
        for (int i = 0; i < strings.length; i++) {
            MachineInput input = map.get(strings[i]);
            if (input == null || input.amount < amounts[i]) {
                return false;
            }
        }
        lastMatch = map;
        return true;
    }

    void consume(BlockMenu menu, int[] slots) {
        for (int i = 0; i < strings.length; i++) {
            int consume = amounts[i];
            for (int index : lastMatch.get(strings[i]).indices) {
                int slot = slots[index];
                int amt = menu.getItemInSlot(slot).getAmount();
                if (amt >= consume) {
                    menu.consumeItem(slot, consume, true);
                    break;
                }
                else {
                    menu.consumeItem(slot, amt, true);
                    consume -= amt;
                }
            }
        }
    }

}

