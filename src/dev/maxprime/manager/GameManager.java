package dev.maxprime.manager;

import java.util.ArrayList;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.FireworkEffect.Builder;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import dev.maxprime.MaxGame;

public class GameManager {
	
	public GameState gamestate = GameState.PRESTARTING;
	public Mode mode = Mode.KNOCKBACK;
	
	private KitManager kitManager;
	private BlockManager blockManager;
	private ScoreboardManager scoreboardManager;
	
	public GameManager(KitManager kitManager, BlockManager blockManager, ScoreboardManager scoreboardManager) {
		this.blockManager = blockManager;
		this.kitManager = kitManager;
		this.scoreboardManager = scoreboardManager;
	}
	
	public void setMode(Mode mode) {
		this.mode = mode;
	}
	
	public Player player1;
	public Player player2;
	public Player winner;
	
	public void setPlayers(Player player1, Player player2) {
		this.player1 = player1;
		this.player2 = player2;
	}
	
	public void setGameState(GameState newState) {
		Plugin plugin = Bukkit.getPluginManager().getPlugin("MaxGame");
		gamestate = newState;
		switch (newState) {
			case PRESTARTING:
				blockManager.destroyAllBlocks();
				blockManager.clearBlockList();
				for (Player player : Bukkit.getOnlinePlayers()) {
					player.setGameMode(GameMode.SPECTATOR);
					player.setHealth(20d);
					player.setFoodLevel(20);
					for (PotionEffect effect : player.getActivePotionEffects()) {
						PotionEffectType effectType = effect.getType();
						player.removePotionEffect(effectType);
					}
					
				}
				// set mode
				// clear scoreboard
				// set teams
				// allow joining
				return;
			case STARTING:
				player1.setGameMode(GameMode.SURVIVAL);
				player2.setGameMode(GameMode.SURVIVAL);
				for (Player player : Bukkit.getOnlinePlayers()) {
					ArrayList<String> scoreboardText = new ArrayList<String>();
					scoreboardText.add("");
					scoreboardText.add(ChatColor.RED + "Red: "+ChatColor.WHITE+player1.getDisplayName());
					scoreboardText.add(ChatColor.BLUE + "Blue: "+ChatColor.WHITE+player2.getDisplayName());
					scoreboardText.add(" ");
					scoreboardManager.setScoreboardText(scoreboardText);
					scoreboardManager.show(player);
					BukkitRunnable countdownRunnable = new BukkitRunnable() {
						private int count = 3;
						
						@Override
						public void run() {
							if (count > 0) {
								Long count2 = (long) count;
								player.sendMessage(count2.toString() + ".");
								count--;
							} else {
								player.sendMessage("Go!");
								setGameState(GameState.MIDGAME);
								this.cancel();
								return;
							}
						}
					};
					
					countdownRunnable.runTaskTimer(plugin, 0L, 20L);
				}
				switch (mode) {
					case NORMAL:
						kitManager.givePlayerStandardKit(player1);
						kitManager.givePlayerStandardKit(player2);
						break;
					case GOD:
						kitManager.givePlayerGodKit(player1);
						kitManager.givePlayerGodKit(player2);
						break;
					case KNOCKBACK:
						kitManager.givePlayerKBKit(player1);
						kitManager.givePlayerKBKit(player2);
						break;
				}
				player1.teleport(new Location(Bukkit.getWorld("world"), 0.5d, 101d, 9.5d, 180f, 0f));
				player2.teleport(new Location(Bukkit.getWorld("world"), 0.5d, 101d, -8.5d, 0f, 0f));
				
				break;
			case MIDGAME:
				// set side scoreboard
				// setup player respawning
				// log blocks placed and destroyed
				// setup 3 seconds, new item shit
				break;
			case FINISH:
				for (Player player : Bukkit.getOnlinePlayers()) {
					player.sendMessage(winner.getDisplayName() + " is the winner! Congrats to them!");
					ArrayList<String> scoreboardText = new ArrayList<String>();
					scoreboardText.add("");
					scoreboardText.add(winner.getDisplayName() + " won!");
					scoreboardText.add(" ");
					scoreboardManager.setScoreboardText(scoreboardText);
					scoreboardManager.show(player);
					player.setGameMode(GameMode.SPECTATOR);
					player.teleport(new Location(Bukkit.getWorld("world"), 0.5d, 101d, 0.5d));
				}
				
				
				BukkitRunnable fireworkRunnable = new BukkitRunnable() {
					private int count = 3;
					
					@Override
					public void run() {
						if (count > 0) {
							makeFirework().eject();
							count--;
						} else {
							this.cancel();
							return;
						}
					}
				};
				
				fireworkRunnable.runTaskTimer(plugin, 0L, 20L);
				MaxGame.scheduler.runTaskLater(plugin, () -> {
					this.setGameState(GameState.PRESTARTING);
				}, 60);
				break;
		}
	}
	
	public GameState getGameState() {
		return gamestate;
	}
	
	public Firework makeFirework() {
		Firework firework = (Firework) Bukkit.getWorld("world").spawnEntity(
				new Location(Bukkit.getWorld("world"), 0.5d, 101d, 0.5d),
				EntityType.FIREWORK);
		FireworkMeta fireworkMeta = firework.getFireworkMeta();
		fireworkMeta.setPower(1);
		
		Builder builder = FireworkEffect.builder();
		builder.withColor(Color.BLUE);
		builder.flicker(true);
		builder.withFade(Color.GREEN);
		builder.withTrail();
		FireworkEffect effect = builder.build();
		fireworkMeta.addEffect(effect);
		firework.setFireworkMeta(fireworkMeta);
		
		return firework;
	}

}
