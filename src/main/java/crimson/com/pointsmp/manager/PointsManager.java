package crimson.com.pointsmp.manager;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class PointsManager {
    private final JavaPlugin plugin;
    private final File pointsFile;
    private FileConfiguration pointsConfig;

    public PointsManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.pointsFile = new File(plugin.getDataFolder(), "points.yml");
        loadPointsConfig();
    }

    private void loadPointsConfig() {
        if (!pointsFile.exists()) {
            pointsFile.getParentFile().mkdirs();
            try {
                pointsFile.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().severe("Could not create points.yml: " + e.getMessage());
            }
        }
        pointsConfig = YamlConfiguration.loadConfiguration(pointsFile);
    }

    public void savePointsConfig() {
        try {
            pointsConfig.save(pointsFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save points.yml: " + e.getMessage());
        }
    }

    public int getPoints(Player player) {
        return getPoints(player.getUniqueId());
    }

    public int getPoints(UUID uuid) {
        return pointsConfig.getInt("points." + uuid, 0);
    }

    public void setPoints(Player player, int points) {
        setPoints(player.getUniqueId(), points);
    }

    public void setPoints(UUID uuid, int points) {
        pointsConfig.set("points." + uuid, Math.max(0, points));
        savePointsConfig();
    }

    public void addPoints(Player player, int amount) {
        addPoints(player.getUniqueId(), amount);
    }

    public void addPoints(UUID uuid, int amount) {
        int currentPoints = getPoints(uuid);
        setPoints(uuid, currentPoints + amount);
    }

    public void removePoints(Player player, int amount) {
        removePoints(player.getUniqueId(), amount);
    }

    public void removePoints(UUID uuid, int amount) {
        int currentPoints = getPoints(uuid);
        setPoints(uuid, Math.max(0, currentPoints - amount));
    }

    public String getPlayerName(UUID uuid) {
        return pointsConfig.getString("names." + uuid, "Unknown");
    }

    public void updatePlayerName(Player player) {
        pointsConfig.set("names." + player.getUniqueId(), player.getName());
        savePointsConfig();
    }
}
