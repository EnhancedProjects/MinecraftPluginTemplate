package com.enhancedprojects.template.data;

import com.enhancedprojects.enhancedspigot.common.IDependencyProvider;
import com.enhancedprojects.enhancedspigot.data.repository.iface.IDataRepository;
import com.enhancedprojects.enhancedspigot.data.repository.impl.AsyncDataRepository;
import com.enhancedprojects.enhancedspigot.data.service.AbstractDataService;
import com.enhancedprojects.enhancedspigot.data.storage.IDataStorage;
import com.enhancedprojects.enhancedspigot.data.storage.MemoryDataStorage;
import com.enhancedprojects.enhancedspigot.data.util.PriorityMapUtil;
import com.enhancedprojects.template.data.entity.base.ExampleEntity;
import lombok.Getter;

import java.util.UUID;

public class ExampleDataService extends AbstractDataService<UUID, ExampleEntity> {

	public ExampleDataService(IDependencyProvider dependencyProvider) {
		super(dependencyProvider);

		this.autosave(5 * 60 * 20);
	}

	public AsyncDataRepository<UUID, ExampleEntity> getRepository() {
		return (AsyncDataRepository<UUID, ExampleEntity>) this.repository;
	}

	public IDataStorage<UUID, ExampleEntity> getStorage() {
		return this.storage;
	}

	@Override
	protected IDataStorage<UUID, ExampleEntity> initStorage() {
		return new MemoryDataStorage<>();
	}

	@Override
	protected IDataRepository<UUID, ExampleEntity> initRepository() {
		return new AsyncDataRepository<>(this.databaseController, this.storage, this.plugin, PriorityMapUtil.userCache()) {};
	}

	@Override
	public void start() {
		this.getRepository().loadAsyncAll();
	}

	@Override
	public void reload() {

	}

	@Override
	public void close() {
		this.repository.saveAll();
	}
}
