package dev.maxprime.listener;

import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

import dev.maxprime.MaxGame;
import dev.maxprime.manager.BlockManager;

public class OnPlaceBlock implements Listener {
	
	public BlockManager blockManager = MaxGame.blockManager;
	
	@EventHandler
	public void onBlockPlace(BlockPlaceEvent e) {
		if (e.isCancelled()) return;
		
		Block block = e.getBlockPlaced();
		blockManager.addBlock(block);

	}
	
}
