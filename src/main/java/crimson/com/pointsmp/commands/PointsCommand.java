package crimson.com.pointsmp.commands;

import crimson.com.pointsmp.manager.PointsManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class PointsCommand implements CommandExecutor {
    private final PointsManager pointsManager;

    public PointsCommand(PointsManager pointsManager) {
        this.pointsManager = pointsManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            if (sender instanceof Player player) {
                int points = pointsManager.getPoints(player);
                player.sendMessage("§6Your Points: §b" + points);
                return true;
            } else {
                sender.sendMessage("§cOnly players can check their own points!");
                return true;
            }
        }

        if (args.length == 1) {
            Player targetPlayer = Bukkit.getPlayer(args[0]);
            if (targetPlayer == null) {
                sender.sendMessage("§cPlayer not found: " + args[0]);
                return true;
            }
            int points = pointsManager.getPoints(targetPlayer);
            sender.sendMessage("§6" + targetPlayer.getName() + "'s Points: §b" + points);
            return true;
        }

        if (args.length < 3) {
            sender.sendMessage("§cUsage: /points [player] or /points <add|remove|set> <player> <amount>");
            return true;
        }

        if (!sender.hasPermission("pointsmp.admin")) {
            sender.sendMessage("§cYou don't have permission to use this command!");
            return true;
        }

        String action = args[0].toLowerCase();
        Player targetPlayer = Bukkit.getPlayer(args[1]);
        if (targetPlayer == null) {
            sender.sendMessage("§cPlayer not found: " + args[1]);
            return true;
        }

        int amount;
        try {
            amount = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            sender.sendMessage("§cAmount must be a number!");
            return true;
        }

        switch (action) {
            case "add":
                pointsManager.addPoints(targetPlayer, amount);
                sender.sendMessage("§aAdded §b" + amount + " §apoints to §b" + targetPlayer.getName());
                targetPlayer.sendMessage("§aYou received §b" + amount + " §apoints!");
                break;
            case "remove":
                pointsManager.removePoints(targetPlayer, amount);
                sender.sendMessage("§cRemoved §b" + amount + " §cpoints from §b" + targetPlayer.getName());
                targetPlayer.sendMessage("§cYou lost §b" + amount + " §cpoints!");
                break;
            case "set":
                pointsManager.setPoints(targetPlayer, amount);
                sender.sendMessage("§aSet §b" + targetPlayer.getName() + "'s §apoints to §b" + amount);
                targetPlayer.sendMessage("§aYour points have been set to §b" + amount);
                break;
            default:
                sender.sendMessage("§cUnknown action: " + action);
                sender.sendMessage("§cUsage: /points <add|remove|set> <player> <amount>");
                return true;
        }

        return true;
    }
}
