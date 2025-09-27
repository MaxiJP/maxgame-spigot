package dev.maxprime.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

import dev.maxprime.MaxGame;
import dev.maxprime.manager.GameManager;
import dev.maxprime.manager.GameState;

public class OnDeathEvent implements Listener {

	@EventHandler
	public void onDeathEvent(EntityDamageEvent e) {
		GameManager gameManager = MaxGame.gameManager;
		if (e.getEntity() instanceof Player) {	
			Player p = (Player) e.getEntity();
			Double afterDamage = p.getHealth()-e.getDamage();
			
			if (afterDamage <= 0) {
				e.setCancelled(true);
				p.setHealth(20);
				if (gameManager.getGameState() == GameState.MIDGAME) {
					if (p.equals(gameManager.player1)) {
						gameManager.winner = gameManager.player2;
						gameManager.setGameState(GameState.FINISH);
					} else if (p.equals(gameManager.player2)) {
						gameManager.winner = gameManager.player1;
						gameManager.setGameState(GameState.FINISH);
					}
				}
			} else if (p.getLocation().getY() <= 95) {
				e.setCancelled(true);
				p.setHealth(20);
				if (gameManager.getGameState() == GameState.MIDGAME) {
					if (p.equals(gameManager.player1)) {
						gameManager.winner = gameManager.player2;
						gameManager.setGameState(GameState.FINISH);
					} else if (p.equals(gameManager.player2)) {
						gameManager.winner = gameManager.player1;
						gameManager.setGameState(GameState.FINISH);
					}
				}
			}
		}
	}
}
