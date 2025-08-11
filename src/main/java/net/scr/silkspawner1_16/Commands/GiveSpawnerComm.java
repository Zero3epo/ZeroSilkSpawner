package net.scr.silkspawner1_16.Commands;

import net.scr.silkspawner1_16.SilkSpawner1_16;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class GiveSpawnerComm implements CommandExecutor {
    private final SilkSpawner1_16 plugin;

    public GiveSpawnerComm(SilkSpawner1_16 plugin) {
        this.plugin = plugin;
    }

    public static ItemStack ItemSpawner = new ItemStack(Material.SPAWNER);
    public static ItemMeta MetaSpawner;
    public static PersistentDataContainer DataSpawner;
    public static EntityType spawnType;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {

        if(sender instanceof Player) {
            Player p = (Player) sender;

            MetaSpawner = ItemSpawner.getItemMeta();
            DataSpawner = MetaSpawner.getPersistentDataContainer();


            ItemStack CommSp = new ItemStack(Material.SPAWNER);
            ItemMeta meta = CommSp.getItemMeta();
            PersistentDataContainer pdc = meta.getPersistentDataContainer();

            if(args.length == 1) {


                String mobStr = args[0];
                boolean isValidMob = true;
                EntityType mob = null;

                try {
                    mob = EntityType.valueOf(mobStr.toUpperCase()); // Пробуем получить моба
                } catch (IllegalArgumentException e) {
                    isValidMob = false;
                }


                if(isValidMob) {
                    spawnType = EntityType.valueOf(mobStr.toUpperCase());

                    String spName = this.plugin.getConfig().getString("name-spawner");
                    spName = spName.replace("%mob_sp%", spawnType.name());
                    MetaSpawner.setDisplayName(ChatColor.translateAlternateColorCodes('&', spName));

                    String spMob = this.plugin.getConfig().getString("data-spawner");
                    spMob = spMob.replace("%mob_sp%", spawnType.name());
                    MetaSpawner.setLore((List.of(ChatColor.translateAlternateColorCodes('&', spMob))));

                    DataSpawner.set(new NamespacedKey(this.plugin, "ZeroSpawner"), PersistentDataType.STRING, spawnType.name());

                    ItemSpawner.setItemMeta(MetaSpawner);
                    p.getInventory().addItem(ItemSpawner);
                }
            }else if (args.length != 1){
                String errComm = this.plugin.getConfig().getString("err-command");
                p.sendMessage(ChatColor.translateAlternateColorCodes('&', errComm));
            }
        }

        return true;
    }
}
