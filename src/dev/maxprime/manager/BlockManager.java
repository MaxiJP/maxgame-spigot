package dev.maxprime.manager;

import java.util.ArrayList;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class BlockManager {
	
	public ArrayList<Block> blocks = new ArrayList<Block>();
	
	public BlockManager() {
		
	}
	
	public void addBlock(Block block) {
		blocks.add(block);
	}
	
	public void clearBlockList() {
		blocks = new ArrayList<Block>();
	}
	
	public void destroyAllBlocks() {
		for (Block block : blocks) {
			block.setType(Material.AIR);
		}
	}
	
	public boolean canDestroyBlock(Player player, Block block) {
		if (player.hasPermission("maxgame.breakallblocks")) return true;
		
		for (Block block_cur : blocks) {
			if (block.equals(block_cur)) {
				return true;
			}
		}
		return false;
	}

}
