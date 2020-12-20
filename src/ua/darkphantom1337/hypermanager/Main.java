package ua.darkphantom1337.hypermanager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public class Main extends JavaPlugin {

	public ConfigFile cfg;

	public List<UUID> weather_allow_one_cmd = new ArrayList<UUID>();
	public List<UUID> time_allow_one_cmd = new ArrayList<UUID>();
	public HashMap<String,Voting> current_voting = new HashMap<String,Voting>();
	public HashMap<String,Integer> weather_period = new HashMap<String,Integer>();
	public HashMap<String,Integer> time_period = new HashMap<String,Integer>();

	public void onEnable() {
		try {
			cfg = new ConfigFile(this, "config.yml");
			Bukkit.getPluginManager().registerEvents(new Events(this), this);
			getCommand("vote").setExecutor(new VoteCMD(this));
			run();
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
	
	public void run() {
		new BukkitRunnable() {
			
			@Override
			public void run() {
				for(String s: weather_period.keySet()) {
					Integer time = weather_period.get(s);
					if (time <= 0) {
						weather_period.remove(s);
					} else {
						weather_period.put(s, time-1);
					}
				}
				for(String s: time_period.keySet()) {
					Integer time = time_period.get(s);
					if (time <= 0) {
						time_period.remove(s);
					} else {
						time_period.put(s, time-1);
					}
				}
			}
		}.runTaskTimer(this, 20, 20);
	}

}
