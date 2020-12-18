package ua.darkphantom1337.hypermanager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

	public ConfigFile cfg;

	public List<UUID> weather_allow_one_cmd = new ArrayList<UUID>();
	public List<UUID> time_allow_one_cmd = new ArrayList<UUID>();
	public HashMap<String,Voting> current_voting = new HashMap<String,Voting>();

	public void onEnable() {
		try {
			cfg = new ConfigFile(this, "config.yml");
			Bukkit.getPluginManager().registerEvents(new Events(this), this);
			getCommand("vote").setExecutor(new VoteCMD(this));
			Bukkit.getConsoleSender()
					.sendMessage("§a[§eHyperManager§a] §f-> §aPlugin succesfully enabled! // by Darkphantom1337, 2020");
		} catch (Exception e) {
			Bukkit.getConsoleSender()
					.sendMessage("§c[§eHyperManager§c] §f-> §cError in enabling plugin! Plugin disabled!\nError:"
							+ e.getLocalizedMessage());
			this.setEnabled(false);
		}
	}

	public void onDisable() {
		Bukkit.getConsoleSender()
				.sendMessage("§c[§eHyperManager§c] §f-> §cPlugin succesfully disabled! // by Darkphantom1337, 2020");
	}

}
