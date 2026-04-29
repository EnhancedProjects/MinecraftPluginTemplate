package com.enhancedprojects.template.config;

import com.enhancedprojects.enhancedspigot.command.CommandLocale;
import com.enhancedprojects.enhancedspigot.locale.EnhancedLocale;
import com.enhancedprojects.enhancedspigot.locale.LocaleObject;
import com.enhancedprojects.enhancedspigot.locale.annotation.LocaleDefault;
import com.enhancedprojects.enhancedspigot.locale.annotation.WithPrefix;
import com.enhancedprojects.enhancedspigot.util.CharacterUtil;
import com.enhancedprojects.enhancedspigot.util.DependencyProvider;
import lombok.Getter;

import java.util.List;

@Getter public class Locale extends EnhancedLocale {

	@LocaleDefault(def = "<gradient:red:aqua>EnhancedProjects</gradient> <white>" + CharacterUtil.DOT + " ") private LocaleObject prefix;

	@WithPrefix
	@LocaleDefault(def = "<gray>Plugin has been reloaded")
	private LocaleObject reloaded;

	private CommandLocale command = new CommandLocale();

	public Locale(DependencyProvider provider, String locale) {
		super(provider, locale);
	}

	@Override
	public List<String> supportedLocales() {
		return List.of("en");
	}

	@Override
	public LocaleObject getPrefix() {
		return this.prefix;
	}
}
