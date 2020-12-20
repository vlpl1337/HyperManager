/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.hypermanager;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigFile {

	private FileConfiguration filecfg;
	private Main plugin;
	private File file;
	private String filename;
	private String pluginname;

	public ConfigFile(Main plugin, String filename) {
		this.plugin = plugin;
		this.filename = filename;
		this.pluginname = plugin.getName();
		setupCfgFile();
		if (getCfgFile().isSet(pluginname))
			saveCfgFile();
		else
			firstFill();
	}

	private void setupCfgFile() {
		if (!plugin.getDataFolder().exists())
			plugin.getDataFolder().mkdir();
		file = new File(plugin.getDataFolder(), filename);
		if (!file.exists())
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
				System.out.println("Error in creating file " + filename + "!");
			}
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
			System.out.println("Error in saving file " + filename + "!");
		}
	}

	public void reloadCfgFile() {
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private void firstFill() {
		getCfgFile().set(pluginname, " File: " + filename + " || Author: DarkPhantom1337");
		getCfgFile().set("Vote.Msg",
				"%nick% начал голосование за смену %type% на %value%, голосование действует %time%, для голосования за - напишите команду /vote 1 , против /vote 2");
		getCfgFile().set("Vote.EndMsg", "END MESSAGE");
		getCfgFile().set("Vote.AlreadyVoting", "§aВ этом мире уже идёт голосование, дождитесь его завершения!");
		getCfgFile().set("Vote.NoVoting", "§aВ этом мире голосование ещё не запущено либо уже завершено!");
		getCfgFile().set("Vote.NoVariant", "§aТакого варианта ответа не существует! Есть только '1' и '2'!");
		getCfgFile().set("Vote.WrongCommand", "§aТакой команды нету! Используйте /v 1 чтобы оставить свой голос ЗА и /v 2 чтобы оставить свой голос ПРОТИВ.");
		getCfgFile().set("Vote.VoteSucces", "§aВаш голос принят! Спасибо :-)");
		getCfgFile().set("Vote.AlreadyVote", "§aВы уже проголосовали!");
		getCfgFile().set("Vote.WorldChanged", "§aПри завершении голосования Вы должны находиться в мире в котором его начали.");
		getCfgFile().set("Vote.PeriodMsg", "§aДо следующего использовоания команды осталось %seconds% секунд!");
		getCfgFile().set("Vote.Period", 180);

		getCfgFile().set("Vote.Time", 60);
		getCfgFile().set("Vote.MaxTrue", 10);
		getCfgFile().set("Vote.MaxFalse", 3);
		getCfgFile().set("Vote.ScoreBoard", true);
		getCfgFile().set("Vote.ScoreBoardName", "§eГолосование");
		getCfgFile().set("Vote.ScoreBoardLines", Arrays.asList("Голосование за %type% на %value%", "За - %za%",
				"Против - %protiv%", "Осталось времени - %seconds%"));

		saveCfgFile();
	}

	public String getStr(String path) {
		return getCfgFile().getString(path).replaceAll("&", "§");
	}

	public Boolean getBoolean(String path) {
		return getCfgFile().getBoolean(path);
	}
	
	public List<String> getScoreBoardLines(){
		return getCfgFile().getStringList("Vote.ScoreBoardLines");
	}

	public Integer getInt(String path) {
		return getCfgFile().getInt(path);
	}
}
