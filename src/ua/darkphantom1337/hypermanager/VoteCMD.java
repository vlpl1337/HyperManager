package ua.darkphantom1337.hypermanager;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class VoteCMD implements CommandExecutor {

	private Main plugin;

	public VoteCMD(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length == 1 && sender instanceof Player) {
			Player p = (Player) sender;
			if (plugin.current_voting.containsKey(p.getWorld().getName())) {
				Voting v = plugin.current_voting.get(p.getWorld().getName());
				if (v == null) {
					p.sendMessage("§aВ этом мире голосование ещё не запущено либо уже завершено!");
					return false;
				}
				if (args[0].equals("1")) {
					v.addZa(p);
					return true;
				}
				if (args[0].equals("2")) {
					v.addProtiv(p);
					return true;
				}
				p.sendMessage("§aТакого варианта ответа не существует! Есть только '1' и '2'!");
				return false;
			} else {
				p.sendMessage("§aВ этом мире голосование ещё не запущено!");
				return false;
			}
		}
		sender.sendMessage(
				"§aТакой команды нету! Используйте /v 1 чтобы оставить свой голос ЗА и /v 2 чтобы оставить свой голос ПРОТИВ.");
		return false;
	}

}
