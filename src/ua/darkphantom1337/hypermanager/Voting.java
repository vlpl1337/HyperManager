package ua.darkphantom1337.hypermanager;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.ScoreboardManager;

public class Voting {

	private Player iniciator;
	private String nameworld;
	private Integer votingmaxtime;
	private Integer za;
	private Integer protiv;
	private Integer votingtime;
	private Integer maxtrue;
	private Integer maxfalse;
	private String cmd;
	private String value;
	private Boolean scoreboard, end = false;
	private String type;
	private String overtype;
	private Main plugin;
	private List<UUID> voters;

	public Voting(Player iniciator, String cmd, String type, String overtype, String value, Main plugin) {
		this.iniciator = iniciator;
		this.nameworld = iniciator.getWorld().getName();
		this.cmd = cmd;
		this.type = type;
		this.overtype = overtype;
		this.value = value.replaceAll("day", "день").replaceAll("night", "ночь").replaceAll("clear", "солнечную")
				.replaceAll("rain", "дождливую").replaceAll("thunder", "грозу").replaceAll("sun", "солнечную")
				.replaceAll("storm", "грозу");
		this.plugin = plugin;
		this.votingmaxtime = plugin.cfg.getInt("Vote.Time");
		this.maxtrue = plugin.cfg.getInt("Vote.MaxTrue");
		this.maxfalse = plugin.cfg.getInt("Vote.MaxFalse");
		this.scoreboard = plugin.cfg.getBoolean("Vote.ScoreBoard");
		this.za = 1;
		this.protiv = 0;
		this.votingtime = 0;
		this.voters = new ArrayList<UUID>();
		this.voters.add(iniciator.getUniqueId());
		if (plugin.weather_period.containsKey(iniciator.getWorld().getName())) {
			iniciator.sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
					"" + plugin.weather_period.get(iniciator.getWorld().getName())));
			plugin.current_voting.remove(iniciator.getWorld().getName());
			return;
		}
		if (plugin.time_period.containsKey(iniciator.getWorld().getName())) {
			iniciator.sendMessage(plugin.cfg.getStr("Vote.PeriodMsg").replaceAll("%seconds%",
					"" + plugin.time_period.get(iniciator.getWorld().getName())));
			plugin.current_voting.remove(iniciator.getWorld().getName());
			return;
		}
		sendVotingMsg();
		startVoting();
	}

	private void sendVotingMsg() {
		for (Entity p : iniciator.getWorld().getEntitiesByClass(Player.class))
			p.sendMessage(plugin.cfg.getStr("Vote.Msg").replaceAll("%nick%", iniciator.getDisplayName())
					.replaceAll("%type%", overtype).replaceAll("%time%", "" + votingtime).replaceAll("%value%", value));
	}

	private void updateBoard() {
		ScoreboardManager n = Bukkit.getScoreboardManager();
		Scoreboard a = n.getNewScoreboard();
		@SuppressWarnings("deprecation")
		Objective ScoreBoardNorma = a.registerNewObjective("Voting", "");
		ScoreBoardNorma.setDisplaySlot(DisplaySlot.SIDEBAR);
		ScoreBoardNorma.setDisplayName(plugin.cfg.getStr("Vote.ScoreBoardName"));
		List<String> lines = plugin.cfg.getScoreBoardLines();
		int i = lines.size();
		for (String line : lines)
			ScoreBoardNorma.getScore(line.replaceAll("&", "§").replaceAll("%type%", overtype)
					.replaceAll("%value%", value).replaceAll("%za%", "" + za).replaceAll("%protiv%", "" + protiv)
					.replaceAll("%seconds%", "" + (votingmaxtime - votingtime))).setScore(i--);
		for (Entity p : iniciator.getWorld().getEntitiesByClass(Player.class))
			((Player) p).setScoreboard(a);
	}

	private void startVoting() {
		new BukkitRunnable() {

			@Override
			public void run() {
				if (scoreboard)
					updateBoard();
				if (votingtime >= votingmaxtime) {
					if (za > protiv) {
						end(true, this);
						this.cancel();
						return;
					} else {
						end(false, this);
						this.cancel();
						return;
					}
				}
				if (za >= maxtrue) {
					end(true, this);
					this.cancel();
					return;
				}
				if (protiv >= maxfalse) {
					end(false, this);
					this.cancel();
					return;
				}
				votingtime++;
			}
		}.runTaskTimer(plugin, 1, 20);
	}

	public void addZa(Player voter) {
		if (voters.contains(voter.getUniqueId()) == false) {
			this.za++;
			this.voters.add(voter.getUniqueId());
			voter.sendMessage(plugin.cfg.getStr("Vote.VoteSucces"));
		} else
			voter.sendMessage(plugin.cfg.getStr("Vote.AlreadyVote"));
	}

	public void addProtiv(Player voter) {
		if (voters.contains(voter.getUniqueId()) == false) {
			this.protiv++;
			this.voters.add(voter.getUniqueId());
			voter.sendMessage(plugin.cfg.getStr("Vote.VoteSucces"));
		} else
			voter.sendMessage(plugin.cfg.getStr("Vote.AlreadyVote"));
	}
	
	public Boolean isEnd() {
		return this.end;
	}

	private void end(Boolean runcmd, BukkitRunnable rh) {
		this.end = true;
		if (!iniciator.getWorld().getName().equals(nameworld)) {
			iniciator.teleport(Bukkit.getWorld(nameworld).getSpawnLocation());
			iniciator.sendMessage(plugin.cfg.getStr("WorldChanged"));
		}
		if (runcmd) {
			if (type.equals("WEATHER")) {
				plugin.weather_allow_one_cmd.add(iniciator.getUniqueId());
				plugin.weather_period.put(iniciator.getWorld().getName(), plugin.cfg.getInt("Vote.Period"));
			} else {
				plugin.time_allow_one_cmd.add(iniciator.getUniqueId());
				plugin.time_period.put(iniciator.getWorld().getName(), plugin.cfg.getInt("Vote.Period"));
			}
			Bukkit.dispatchCommand(iniciator, cmd.replaceAll("/", ""));
			if (type.equals("WEATHER"))
				plugin.weather_allow_one_cmd.remove(iniciator.getUniqueId());
			else
				plugin.time_allow_one_cmd.remove(iniciator.getUniqueId());
		}
		for (Entity p : iniciator.getWorld().getEntitiesByClass(Player.class)) {
			p.sendMessage(plugin.cfg.getStr("Vote.EndMsg"));
			((Player) p).setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
		}
		rh.cancel();
		plugin.current_voting.remove(iniciator.getWorld().getName());
	}

}
