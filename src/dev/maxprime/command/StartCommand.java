package dev.maxprime.command;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import dev.maxprime.MaxGame;
import dev.maxprime.manager.GameState;

public class StartCommand implements CommandExecutor{

	@Override
	public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
		if (args.length != 2) {
			sender.sendMessage("Usage: /start <player1> <player2>");
			return true;
		}
		
		Player player1 = Bukkit.getPlayer(args[0]);
		Player player2 = Bukkit.getPlayer(args[1]);
		
		if (player1 == null || player2 == null) {
			sender.sendMessage("One or both player couldn't be found.");
			return true;
		}
		
		if (MaxGame.gameManager.getGameState().equals(GameState.PRESTARTING)) {
			MaxGame.gameManager.setPlayers(player1, player2);
			MaxGame.gameManager.setGameState(GameState.STARTING);
		} else {
			sender.sendMessage(ChatColor.RED + "Wait for this round to finish.");
		}

		return true;
	}
	


}
