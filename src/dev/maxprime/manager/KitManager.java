package dev.maxprime.manager;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class KitManager {
	
	public KitManager() {
		
	}
	
	public void givePlayerStandardKit(Player player) {
		player.getInventory().clear();
		player.getInventory().addItem(new ItemStack(Material.STONE_SWORD, 1));
		player.getInventory().addItem(new ItemStack(Material.WOOL, 64));
		player.getInventory().addItem(new ItemStack(Material.GOLDEN_APPLE, 4));
		player.getInventory().addItem(new ItemStack(Material.FISHING_ROD, 1));
		ItemStack[] armour = {
				new ItemStack(Material.LEATHER_BOOTS, 1),
				new ItemStack(Material.LEATHER_LEGGINGS, 1),
				new ItemStack(Material.CHAINMAIL_HELMET, 1),
				new ItemStack(Material.CHAINMAIL_CHESTPLATE, 1)
		};
		player.getInventory().setArmorContents(armour);
	}
	
	public void givePlayerGodKit(Player player) {
		player.getInventory().clear();
		player.getInventory().addItem(new ItemStack(Material.DIAMOND_SWORD, 1));
		player.getInventory().addItem(new ItemStack(Material.WOOL, 64));
		player.getInventory().addItem(new ItemStack(Material.GOLDEN_APPLE, 16));
		ItemStack[] armour = {
				new ItemStack(Material.IRON_BOOTS, 1),
				new ItemStack(Material.IRON_LEGGINGS, 1),
				new ItemStack(Material.DIAMOND_HELMET, 1),
				new ItemStack(Material.DIAMOND_CHESTPLATE, 1)
				
				
		};
		player.getInventory().setArmorContents(armour);
	}
	
	public void givePlayerKBKit(Player player) {
		player.getInventory().clear();
		
		ItemStack KBStick = new ItemStack(Material.RAW_FISH, 1);
		KBStick.addUnsafeEnchantment(Enchantment.KNOCKBACK, 1);
		
		player.getInventory().addItem(KBStick);
		player.getInventory().addItem(new ItemStack(Material.WOOL, 64));
		player.getInventory().addItem(new ItemStack(Material.GOLDEN_APPLE, 16));
		ItemStack[] armour = {
				new ItemStack(Material.IRON_BOOTS, 1),
				new ItemStack(Material.IRON_LEGGINGS, 1),
				new ItemStack(Material.IRON_CHESTPLATE, 1),
				new ItemStack(Material.IRON_HELMET, 1)
				
		};
		player.getInventory().setArmorContents(armour);
	}

}
