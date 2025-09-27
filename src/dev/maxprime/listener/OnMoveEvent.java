package dev.maxprime.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import dev.maxprime.MaxGame;
import dev.maxprime.manager.GameManager;
import dev.maxprime.manager.GameState;

public class OnMoveEvent implements Listener {
	
	public GameManager gm = MaxGame.gameManager;
	
	@EventHandler
	public void onMoveEvent(PlayerMoveEvent e) {
		Player p = e.getPlayer();
		if (gm.getGameState().equals(GameState.STARTING)) {
			if (p.equals(gm.player1) || p.equals(gm.player2)) {
				e.setCancelled(true);
			}
		}
	}
}
