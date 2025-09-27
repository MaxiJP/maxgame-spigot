package dev.maxprime.listener;

import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import dev.maxprime.MaxGame;

public class OnBlockBreak implements Listener {

	@EventHandler
	public void onBlockBreak(BlockBreakEvent e) {
		Player player = e.getPlayer();
		Block block = e.getBlock();
		boolean canBreak = MaxGame.blockManager.canDestroyBlock(player, block);

		if (!canBreak) {
			e.setCancelled(true);
			e.getPlayer().sendMessage(ChatColor.RED + "" + ChatColor.BOLD + "You can only break blocks placed by a player!");
		}
	}
	
}
