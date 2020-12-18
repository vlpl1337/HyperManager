package ua.darkphantom1337.hypermanager;

import java.util.Arrays;
import java.util.List;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class Events implements Listener {

	private Main plugin;

	public Events(Main plugin) {
		this.plugin = plugin;

	}

	private List<String> timecmd = Arrays.asList("/time", "/etime");
	private List<String> dncmd = Arrays.asList("/day", "/eday", "/night", "/enight");
	private List<String> cmiwea = Arrays.asList("/sun", "/rain", "/storm");

	@EventHandler
	public void onCMD(PlayerCommandPreprocessEvent e) {
		String[] cmd = e.getMessage().split(" ");
		if (cmd.length == 0)
			return;
		if (cmd[0].equals("/weather") && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& (cmd.length == 1 || cmd.length == 2)
				&& plugin.weather_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
				&& (e.getPlayer().hasPermission("essentials.weather")
						|| e.getPlayer().hasPermission("cmi.command.weather"))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
				plugin.current_voting.put(e.getPlayer().getWorld().getName(),
						new Voting(e.getPlayer(), e.getMessage(), "WEATHER", "погоды", cmd[1], plugin));
			} else {
				e.getPlayer().sendMessage("§aВ этом мире уже идёт голосование, дождитесь его завершения!");
				return;
			}
		}

		if (timecmd.contains(cmd[0].toLowerCase()) && cmd.length >= 2 && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& plugin.time_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
				&& (e.getPlayer().hasPermission("essentials.time.set")
						|| e.getPlayer().hasPermission("cmi.command.time"))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
				plugin.current_voting.put(e.getPlayer().getWorld().getName(),
						new Voting(e.getPlayer(), e.getMessage(), "TIME", "времени", cmd[1], plugin));
			} else {
				e.getPlayer().sendMessage("§aВ этом мире уже идёт голосование, дождитесь его завершения!");
				return;
			}
		}
		if (dncmd.contains(cmd[0].toLowerCase()) && cmd.length == 1 && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& plugin.time_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
				&& (e.getPlayer().hasPermission("essentials.time.set")
						|| e.getPlayer().hasPermission("cmi.command.time"))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
				plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(), e.getMessage(),
						"TIME", "времени", cmd[0].replaceAll("/", ""), plugin));
			} else {
				e.getPlayer().sendMessage("§aВ этом мире уже идёт голосование, дождитесь его завершения!");
				return;
			}
		}
		if (dncmd.contains(cmd[0].toLowerCase()) && cmd.length >= 2 && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& plugin.time_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
				&& (e.getPlayer().hasPermission("essentials.time.set")
						|| e.getPlayer().hasPermission("cmi.command.time"))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
				plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(), e.getMessage(),
						"TIME", "времени", cmd[1].replaceAll("/", ""), plugin));
			} else {
				e.getPlayer().sendMessage("§aВ этом мире уже идёт голосование, дождитесь его завершения!");
				return;
			}
		}
		if (cmiwea.contains(cmd[0].toLowerCase()) && cmd.length == 1 && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& plugin.weather_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
				&& (e.getPlayer().hasPermission("cmi.command.time"))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
				plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(), e.getMessage(),
						"WEATHER", "погоды", cmd[0].replaceAll("/", ""), plugin));
			} else {
				e.getPlayer().sendMessage("§aВ этом мире уже идёт голосование, дождитесь его завершения!");
				return;
			}
		}
	}
}
