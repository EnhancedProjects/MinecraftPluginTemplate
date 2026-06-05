package com.enhancedprojects.template;

import com.enhancedprojects.enhancedspigot.data.DatabaseController;
import com.enhancedprojects.enhancedspigot.plugin.EnhancedPlugin;
import com.enhancedprojects.template.command.ExampleCommand;
import com.enhancedprojects.template.config.Locale;
import com.enhancedprojects.template.config.Settings;
import com.enhancedprojects.template.data.ExampleDataService;
import com.enhancedprojects.template.data.entity.base.ExampleEntity;
import com.enhancedprojects.template.listener.ExampleListener;

import java.util.List;
import java.util.Map;

public final class PluginTemplate extends EnhancedPlugin {
	@Override
	public void load() {
		Settings settings = this.useConfiguration(new Settings(this));
		Locale locale = this.useLocale(new Locale(this.dependencyProvider, settings.getLocale()));

		DatabaseController databaseController = this.enableDatabase(settings.getDatabase());
		this.enableMigrations(1, Map.of());

		databaseController.registerEntities(ExampleEntity.class.getPackageName());
		this.dependencyProvider.register(new ExampleDataService(this.dependencyProvider)).start();

		this.enableCommands(locale.getCommand())
			.registerCommands(ExampleCommand.class.getPackageName());
		this.registerListeners(ExampleListener.class.getPackageName());
	}

	@Override
	public void postLoad() {

	}

	@Override
	protected void reloadImpl() {

	}

	@Override
	public void unload() {

	}

	@Override
	protected List<String> requiredPlugins() {
		return List.of();
	}
}
