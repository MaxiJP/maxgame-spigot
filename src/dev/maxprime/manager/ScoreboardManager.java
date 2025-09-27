package dev.maxprime.manager;

import java.util.ArrayList;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;

public class ScoreboardManager {
	
	public ScoreboardManager() {
		
	}
	
	private Scoreboard scoreboard;
	private Objective objective;
	
	public void setScoreboardText(ArrayList<String> scores) {
		scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();
		objective = scoreboard.registerNewObjective("sidebar", "dummy");
		
		objective.setDisplaySlot(DisplaySlot.SIDEBAR);
		objective.setDisplayName(ChatColor.BLUE + "" + ChatColor.BOLD + "   MaxPvP Testing  ");
		
		scores.add(ChatColor.GREEN + "" + ChatColor.BOLD + "eu.maxpvp.net");
		
		int currentScore = scores.size();
		
		for (String scoreText : scores) {
			Score score = objective.getScore(scoreText);
			score.setScore(currentScore);
			currentScore--;
		}
		
	}
	
	public void show(Player player) {
		player.setScoreboard(scoreboard);
	}

}
