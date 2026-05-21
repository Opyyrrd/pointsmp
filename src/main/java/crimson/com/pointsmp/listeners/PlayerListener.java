package crimson.com.pointsmp.listeners;

import crimson.com.pointsmp.manager.PointsManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerListener implements Listener {
    private final PointsManager pointsManager;
    private static final int KILL_POINTS = 10;
    private static final int DEATH_PENALTY = 5;

    public PlayerListener(PointsManager pointsManager) {
        this.pointsManager = pointsManager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        pointsManager.updatePlayerName(player);
        int points = pointsManager.getPoints(player);
        player.sendMessage("§6Welcome back! Your Points: §b" + points);
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player deadPlayer = event.getEntity();
        Player killer = deadPlayer.getKiller();

        // Award points to killer
        if (killer != null && !killer.equals(deadPlayer)) {
            pointsManager.addPoints(killer, KILL_POINTS);
            killer.sendMessage("§a+§b" + KILL_POINTS + " §apoints for killing §b" + deadPlayer.getName());
        }

        // Deduct points from dead player
        pointsManager.removePoints(deadPlayer, DEATH_PENALTY);
        deadPlayer.sendMessage("§c-§b" + DEATH_PENALTY + " §cpoints for dying");
    }
}
