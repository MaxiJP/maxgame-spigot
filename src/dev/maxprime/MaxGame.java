package dev.maxprime;

import java.util.ArrayList;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitScheduler;

import dev.maxprime.command.*;
import dev.maxprime.listener.*;
import dev.maxprime.manager.*;

public class MaxGame extends JavaPlugin {
	
	public static KitManager kitManager = new KitManager();
	public static BlockManager blockManager = new BlockManager();
	public static ScoreboardManager scoreboardManager = new ScoreboardManager();
	public static GameManager gameManager = new GameManager(kitManager, blockManager, scoreboardManager);
	
	public static BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
	
	@Override
	public void onEnable() {
		Bukkit.getLogger().info("Hello, Max!");
		
		getCommand("start").setExecutor(new StartCommand());
		getCommand("mode").setExecutor(new SetModeCommand());
		getCommand("ping").setExecutor(new PingPongCommand());
		
		Bukkit.getPluginManager().registerEvents(new OnPlaceBlock(), this);
		Bukkit.getPluginManager().registerEvents(new OnDeathEvent(), this);
		Bukkit.getPluginManager().registerEvents(new OnJoinEvent(), this);
		Bukkit.getPluginManager().registerEvents(new OnBlockBreak(), this);
		Bukkit.getPluginManager().registerEvents(new OnMoveEvent(), this);
		Bukkit.getPluginManager().registerEvents(new OnChatEvent(), this);
		
		ArrayList<String> scores = new ArrayList<String>();
		scores.add("");
		scores.add("Welcome!");
		scores.add(" ");
		
		scoreboardManager.setScoreboardText(scores);
	}
	
	@Override
	public void onDisable() {
		Bukkit.getLogger().info("baiiii :3");
	}
	
}
