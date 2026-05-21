package crimson.com.pointsmp;

import crimson.com.pointsmp.commands.PointsCommand;
import crimson.com.pointsmp.listeners.PlayerListener;
import crimson.com.pointsmp.manager.PointsManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class Pointsmp extends JavaPlugin {
    private PointsManager pointsManager;

    @Override
    public void onEnable() {
        // Initialize Points Manager
        pointsManager = new PointsManager(this);
        
        // Register commands
        getCommand("points").setExecutor(new PointsCommand(pointsManager));
        
        // Register listeners
        getServer().getPluginManager().registerEvents(new PlayerListener(pointsManager), this);
        
        getLogger().info("PointSMP plugin enabled!");
    }

    @Override
    public void onDisable() {
        if (pointsManager != null) {
            pointsManager.savePointsConfig();
        }
        getLogger().info("PointSMP plugin disabled!");
    }

    public PointsManager getPointsManager() {
        return pointsManager;
    }
}
