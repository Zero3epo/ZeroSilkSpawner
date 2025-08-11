package net.scr.silkspawner1_16;

import net.scr.silkspawner1_16.Commands.GiveSpawnerComm;
import net.scr.silkspawner1_16.Listener.BreakSPawner;
import net.scr.silkspawner1_16.Listener.SetBlock;
import org.bukkit.plugin.java.JavaPlugin;

public final class SilkSpawner1_16 extends JavaPlugin {

    @Override
    public void onEnable() {
        System.out.println("[SilkSpawner] plugin has enable");

        saveDefaultConfig();

        getServer().getPluginManager().registerEvents(new BreakSPawner(this), this);
        getServer().getPluginManager().registerEvents(new SetBlock(this), this);
        getCommand("giveSpawner").setExecutor(new GiveSpawnerComm(this));

    }

    @Override
    public void onDisable() {
        System.out.println("[SilkSpawner] plugin has disable");
    }
}
