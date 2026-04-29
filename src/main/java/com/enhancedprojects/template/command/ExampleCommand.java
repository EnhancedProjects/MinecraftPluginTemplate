package com.enhancedprojects.template.command;

import com.enhancedprojects.enhancedspigot.command.CommandLocale;
import com.enhancedprojects.enhancedspigot.command.EnhancedCommand;
import com.enhancedprojects.enhancedspigot.command.annotation.MainCommand;
import com.enhancedprojects.enhancedspigot.common.IDependencyProvider;
import com.enhancedprojects.enhancedspigot.common.annotation.Description;
import com.enhancedprojects.enhancedspigot.plugin.EnhancedPlugin;
import com.enhancedprojects.template.config.Locale;
import com.enhancedprojects.template.config.Settings;
import org.bukkit.command.CommandSender;

@Description("This is an example command") public class ExampleCommand extends EnhancedCommand {
	private final Settings settings;
	private final Locale locale;
	private final EnhancedPlugin plugin;

	public ExampleCommand(IDependencyProvider provider, CommandLocale locale, String groupPath) {
		super(provider, locale, groupPath);

		this.settings = provider.provide(Settings.class);
		this.locale = provider.provide(Locale.class);
		this.plugin = provider.provide(EnhancedPlugin.class);
	}

	@MainCommand
	@Description("This is the main command")
	public void index(CommandSender sender) {

	}

	@Description("Reload plugin")
	public void reload(CommandSender sender) {
		this.plugin.reload();
		this.locale.getReloaded()
			.to(sender);
	}
}
