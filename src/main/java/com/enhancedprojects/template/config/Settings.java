package com.enhancedprojects.template.config;

import com.enhancedprojects.enhancedspigot.config.EnhancedConfig;
import com.enhancedprojects.enhancedspigot.data.connection.DatabaseOptions;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.bukkit.plugin.java.JavaPlugin;

@Getter @NoArgsConstructor public class Settings extends EnhancedConfig {

	private String locale = "en";

	private DatabaseOptions database = new DatabaseOptions();

	public Settings(JavaPlugin plugin) {
		super(plugin, plugin.getDataFolder(), "config");
	}
}
