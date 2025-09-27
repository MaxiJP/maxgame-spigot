package dev.maxprime.command;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PingPongCommand implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
		if (sender instanceof Player) {
			sender.sendMessage(ChatColor.BLUE + "" + ChatColor.BOLD + "Pong! (client)");
		} else {
			sender.sendMessage(ChatColor.RED + "" + ChatColor.BOLD + "Pong! (console)");
		}
		return true;
	}

}
