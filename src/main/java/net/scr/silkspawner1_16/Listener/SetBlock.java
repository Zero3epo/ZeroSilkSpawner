package net.scr.silkspawner1_16.Listener;

import net.scr.silkspawner1_16.SilkSpawner1_16;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;


public class  SetBlock implements Listener {

    private final SilkSpawner1_16 plugin;

    public SetBlock(SilkSpawner1_16 plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onSetBlock(BlockPlaceEvent e){
        Player p = e.getPlayer();
        ItemStack itemHand = p.getInventory().getItemInMainHand();

        if (itemHand == null || !itemHand.hasItemMeta()) return;

        ItemMeta meta = itemHand.getItemMeta();
        if (meta == null) return;

        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        if(e.getBlock().getType() == Material.SPAWNER) {
            if(pdc.has(new NamespacedKey(this.plugin, "ZeroSpawner"), PersistentDataType.STRING)) {
                String mobStr = pdc.get(new NamespacedKey(this.plugin, "ZeroSpawner"), PersistentDataType.STRING);
                EntityType mobType = EntityType.valueOf(mobStr);


                    CreatureSpawner spawner = (CreatureSpawner) e.getBlockPlaced().getState();
                    spawner.setSpawnedType(mobType);
                    spawner.setDelay(10);
                    spawner.update();

            }else return;
        }else return;
    }
}
