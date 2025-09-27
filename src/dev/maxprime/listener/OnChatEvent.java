package dev.maxprime.listener;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import dev.maxprime.MaxGame;
import dev.maxprime.manager.GameState;

public class OnChatEvent implements Listener {
	
	@EventHandler
	public void onChatEvent(AsyncPlayerChatEvent e) {
		Player p = e.getPlayer();
		
		if (e.getMessage().equals("gg")) {
			if (MaxGame.gameManager.getGameState().equals(GameState.FINISH) || MaxGame.gameManager.getGameState().equals(GameState.PRESTARTING)) {
				e.setMessage(ChatColor.GOLD + "" + ChatColor.BOLD + "GG");
				MaxGame.scheduler.runTaskLater(Bukkit.getPluginManager().getPlugin("MaxGame"), () -> {
					p.sendMessage(ChatColor.LIGHT_PURPLE + "+25 Karma!");
				}, 0);
			}
		}
	}

}
