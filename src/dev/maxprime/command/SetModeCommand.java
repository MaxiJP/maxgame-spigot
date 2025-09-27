package dev.maxprime.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import dev.maxprime.MaxGame;
import dev.maxprime.manager.GameManager;
import dev.maxprime.manager.Mode;

public class SetModeCommand implements CommandExecutor {
	
	public GameManager gm = MaxGame.gameManager;

	@Override
	public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
		
		if (args.length != 1) {
			sender.sendMessage("Usage: /mode <normal|god|kb>");
			return true;
		}
		
		switch (args[0]) {
			case "normal":
				gm.setMode(Mode.NORMAL);
				sender.sendMessage("Set mode to normal.");
				break;	
			case "god":
				gm.setMode(Mode.GOD);
				sender.sendMessage("Set mode to god.");
				break;	
			case "kb":
				gm.setMode(Mode.KNOCKBACK);
				sender.sendMessage("Set mode to knockback.");
				break;
			default:
				sender.sendMessage("Usage: /mode <normal|god|kb>");
		}
		
		return true;
	}

}
