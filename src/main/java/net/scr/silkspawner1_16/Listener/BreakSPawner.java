package net.scr.silkspawner1_16.Listener;

import net.scr.silkspawner1_16.SilkSpawner1_16;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class BreakSPawner implements Listener {

    public static ItemStack ItemSpawner = new ItemStack(Material.SPAWNER);
    public static ItemMeta MetaSpawner;
    public static PersistentDataContainer DataSpawner;
    public static EntityType spawnType;

    private final SilkSpawner1_16 plugin;

    public BreakSPawner(SilkSpawner1_16 plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBreakSpawner(BlockBreakEvent e){
        Player p = e.getPlayer();
        ItemStack MainHand = e.getPlayer().getInventory().getItemInMainHand();
        if(e.getBlock().getType() == Material.SPAWNER) {
            if ((MainHand.getType().equals(Material.DIAMOND_PICKAXE)
                    || MainHand.getType().equals(Material.IRON_PICKAXE)
                    || MainHand.getType().equals(Material.GOLDEN_PICKAXE)
                    || MainHand.getType().equals(Material.NETHERITE_PICKAXE)
                    || MainHand.getType().equals(Material.STONE_PICKAXE)
                    || MainHand.getType().equals(Material.WOODEN_PICKAXE))
                    && MainHand.getItemMeta().hasEnchant(Enchantment.SILK_TOUCH)) {

               Location location = e.getBlock().getLocation();
               Block block = e.getBlock();
               CreatureSpawner spawner = (CreatureSpawner) block.getState();
               spawnType = spawner.getSpawnedType();
               if(spawnType == null) {
                   //p.sendMessage("в спавнере не находится моба");
                   e.getBlock().getWorld().dropItemNaturally(location, new ItemStack(Material.SPAWNER));
               }else {
                   //p.sendMessage("в спавнере находился моб: " + Objects.requireNonNull(spawnType).name());

                   //here plugin set spawner info

                    MetaSpawner = ItemSpawner.getItemMeta();
                    DataSpawner = MetaSpawner.getPersistentDataContainer();

                    String spName = this.plugin.getConfig().getString("name-spawner");
                    spName = spName.replace("%mob_sp%", spawnType.name());
                    MetaSpawner.setDisplayName(ChatColor.translateAlternateColorCodes('&', spName));

                    String spMob = this.plugin.getConfig().getString("data-spawner");
                    spMob = spMob.replace("%mob_sp%", spawnType.name());
                    MetaSpawner.setLore((List.of(ChatColor.translateAlternateColorCodes('&', spMob))));


                    DataSpawner.set(new NamespacedKey(this.plugin, "ZeroSpawner"), PersistentDataType.STRING, spawnType.name());

                    ItemSpawner.setItemMeta(MetaSpawner);
                   //here plugin set spawner info

                   e.setCancelled(true);
                   e.getBlock().setType(Material.AIR);

                   e.getBlock().getWorld().dropItemNaturally(location, new ItemStack(ItemSpawner));
               }
           }else return;
        }else return;
    }
}
