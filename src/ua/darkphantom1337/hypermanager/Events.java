package ua.darkphantom1337.hypermanager;

import java.util.Arrays;
import java.util.List;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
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

	@EventHandler(priority = EventPriority.HIGHEST)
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
				if (plugin.weather_period.containsKey(e.getPlayer().getWorld().getName())) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
							"" + plugin.weather_period.get(e.getPlayer().getWorld().getName())));
					return;
				}
				plugin.current_voting.put(e.getPlayer().getWorld().getName(),
						new Voting(e.getPlayer(), e.getMessage(), "WEATHER", "погоды", cmd[1], plugin));
			} else {
				if (plugin.current_voting.get(e.getPlayer().getWorld().getName()) != null
						&& plugin.current_voting.get(e.getPlayer().getWorld().getName()).isEnd() == false) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.AlreadyVoting"));
				} else {
					e.getPlayer().sendMessage(
							plugin.cfg.getStr("§aГолосование завершено! Повторите пожалуйста попытку ещё раз!"));
				}
				return;
			}
		}
		if (timecmd.contains(cmd[0].toLowerCase()) && cmd.length >= 2 && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& plugin.time_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
				&& (e.getPlayer().hasPermission("essentials.time.set")
						|| (e.getPlayer().hasPermission("cmi.command.time")
								&& e.getPlayer().hasPermission("cmi.command.time.edit")))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
				if (plugin.time_period.containsKey(e.getPlayer().getWorld().getName())) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
							"" + plugin.time_period.get(e.getPlayer().getWorld().getName())));
					return;
				}
				plugin.current_voting.put(e.getPlayer().getWorld().getName(),
						new Voting(e.getPlayer(), e.getMessage(), "TIME", "времени", cmd[2], plugin));
			} else {
				if (plugin.current_voting.get(e.getPlayer().getWorld().getName()) != null
						&& plugin.current_voting.get(e.getPlayer().getWorld().getName()).isEnd() == false) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.AlreadyVoting"));
				} else {
					e.getPlayer().sendMessage(
							plugin.cfg.getStr("§aГолосование завершено! Повторите пожалуйста попытку ещё раз!"));
				}
				return;
			}
		}
		if (dncmd.contains(cmd[0].toLowerCase()) && cmd.length == 1 && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& plugin.time_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
				&& (e.getPlayer().hasPermission("essentials.time.set")
						|| (e.getPlayer().hasPermission("cmi.command.time")
								&& e.getPlayer().hasPermission("cmi.command.time.edit")))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {

				if (plugin.time_period.containsKey(e.getPlayer().getWorld().getName())) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
							"" + plugin.time_period.get(e.getPlayer().getWorld().getName())));
					return;
				}
				plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(), e.getMessage(),
						"TIME", "времени", cmd[0].replaceAll("/", ""), plugin));
			} else {
				if (plugin.current_voting.get(e.getPlayer().getWorld().getName()) != null
						&& plugin.current_voting.get(e.getPlayer().getWorld().getName()).isEnd() == false) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.AlreadyVoting"));
				} else {
					e.getPlayer().sendMessage(
							plugin.cfg.getStr("§aГолосование завершено! Повторите пожалуйста попытку ещё раз!"));
				}
				return;
			}
		}
		if (cmd.length == 3 && cmd[0].equals("/cmi") && cmd[1].equals("time")) {
			if (dncmd.contains("/" + cmd[2].toLowerCase()) && !e.getPlayer().hasPermission("hm.vote.bypass")
					&& plugin.time_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
					&& (e.getPlayer().hasPermission("essentials.time.set")
							|| (e.getPlayer().hasPermission("cmi.command.time")
									&& e.getPlayer().hasPermission("cmi.command.time.edit")))) {
				e.setCancelled(true);
				if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
					if (plugin.time_period.containsKey(e.getPlayer().getWorld().getName())) {
						e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
								"" + plugin.time_period.get(e.getPlayer().getWorld().getName())));
						return;
					}
					plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(),
							e.getMessage(), "TIME", "времени", cmd[2].replaceAll("/", ""), plugin));
				} else {
					if (plugin.current_voting.get(e.getPlayer().getWorld().getName()) != null
							&& plugin.current_voting.get(e.getPlayer().getWorld().getName()).isEnd() == false) {
						e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.AlreadyVoting"));
					} else {
						e.getPlayer().sendMessage(
								plugin.cfg.getStr("§aГолосование завершено! Повторите пожалуйста попытку ещё раз!"));
					}
					return;
				}
			}
		}
		if (cmd.length == 4 && cmd[0].equals("/cmi") && cmd[1].equals("time")) {
			if (dncmd.contains("/" + cmd[2].toLowerCase()) && !e.getPlayer().hasPermission("hm.vote.bypass")
					&& plugin.time_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
					&& (e.getPlayer().hasPermission("essentials.time.set")
							|| (e.getPlayer().hasPermission("cmi.command.time")
									&& e.getPlayer().hasPermission("cmi.command.time.edit")))) {
				e.setCancelled(true);
				if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
					if (plugin.time_period.containsKey(e.getPlayer().getWorld().getName())) {
						e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
								"" + plugin.time_period.get(e.getPlayer().getWorld().getName())));
						return;
					}
					plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(),
							e.getMessage(), "TIME", "времени", cmd[3].replaceAll("/", ""), plugin));
				} else {
					if (plugin.current_voting.get(e.getPlayer().getWorld().getName()) != null
							&& plugin.current_voting.get(e.getPlayer().getWorld().getName()).isEnd() == false) {
						e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.AlreadyVoting"));
					} else {
						e.getPlayer().sendMessage(
								plugin.cfg.getStr("§aГолосование завершено! Повторите пожалуйста попытку ещё раз!"));
					}
					return;
				}
			}
		}
		if (dncmd.contains(cmd[0].toLowerCase()) && cmd.length >= 2 && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& plugin.time_allow_one_cmd.contains(e.getPlayer().getUniqueId()) == false
				&& (e.getPlayer().hasPermission("essentials.time.set")
						|| e.getPlayer().hasPermission("cmi.command.time"))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
				if (plugin.time_period.containsKey(e.getPlayer().getWorld().getName())) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
							"" + plugin.time_period.get(e.getPlayer().getWorld().getName())));
					return;
				}
				plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(), e.getMessage(),
						"TIME", "времени", cmd[1].replaceAll("/", ""), plugin));
			} else {
				if (plugin.current_voting.get(e.getPlayer().getWorld().getName()) != null
						&& plugin.current_voting.get(e.getPlayer().getWorld().getName()).isEnd() == false) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.AlreadyVoting"));
				} else {
					e.getPlayer().sendMessage(
							plugin.cfg.getStr("§aГолосование завершено! Повторите пожалуйста попытку ещё раз!"));
				}
				return;
			}
		}
		if (cmd.length >= 3 && cmd[0].equals("/cmi") && cmd[1].equals("weather")) {
			if (cmiwea.contains("/" + cmd[2].toLowerCase()) && !e.getPlayer().hasPermission("hm.vote.bypass")
					&& !plugin.weather_allow_one_cmd.contains(e.getPlayer().getUniqueId())
					&& (e.getPlayer().hasPermission("cmi.command.weather"))) {
				e.setCancelled(true);
				if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
					if (plugin.weather_period.containsKey(e.getPlayer().getWorld().getName())) {
						e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
								"" + plugin.weather_period.get(e.getPlayer().getWorld().getName())));
						return;
					}
					plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(),
							e.getMessage(), "WEATHER", "погоды", cmd[2].replaceAll("/", ""), plugin));
				} else {
					if (plugin.current_voting.get(e.getPlayer().getWorld().getName()) != null
							&& plugin.current_voting.get(e.getPlayer().getWorld().getName()).isEnd() == false) {
						e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.AlreadyVoting"));
					} else {
						e.getPlayer().sendMessage(
								plugin.cfg.getStr("§aГолосование завершено! Повторите пожалуйста попытку ещё раз!"));
					}
					return;
				}
			}
		}
		if (cmd.length == 1 && cmiwea.contains(cmd[0].toLowerCase()) && !e.getPlayer().hasPermission("hm.vote.bypass")
				&& !plugin.weather_allow_one_cmd.contains(e.getPlayer().getUniqueId())
				&& (e.getPlayer().hasPermission("cmi.command.weather"))) {
			e.setCancelled(true);
			if (!plugin.current_voting.containsKey(e.getPlayer().getWorld().getName())) {
				if (plugin.weather_period.containsKey(e.getPlayer().getWorld().getName())) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
							"" + plugin.weather_period.get(e.getPlayer().getWorld().getName())));
					return;
				}
				plugin.current_voting.put(e.getPlayer().getWorld().getName(), new Voting(e.getPlayer(), e.getMessage(),
						"WEATHER", "погоды", cmd[0].replaceAll("/", ""), plugin));
			} else {
				if (plugin.current_voting.get(e.getPlayer().getWorld().getName()) != null
						&& plugin.current_voting.get(e.getPlayer().getWorld().getName()).isEnd() == false) {
					e.getPlayer().sendMessage(plugin.cfg.getStr("Vote.AlreadyVoting"));
				} else {
					e.getPlayer().sendMessage(
							plugin.cfg.getStr("§aГолосование завершено! Повторите пожалуйста попытку ещё раз!"));
				}
				return;
			}
		}
	}
}
