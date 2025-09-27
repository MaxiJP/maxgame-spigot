package dev.maxprime.listener;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import dev.maxprime.MaxGame;
import dev.maxprime.manager.ScoreboardManager;

public class OnJoinEvent implements Listener {
	
	public ScoreboardManager scoreboardManager = MaxGame.scoreboardManager;

	@EventHandler
	public void onJoinEvent(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		p.setGameMode(GameMode.SPECTATOR);
		p.teleport(new Location(Bukkit.getWorld("world"), 0.5d, 101d, 0.5d));
		
		scoreboardManager.show(p);
	}
	
}
