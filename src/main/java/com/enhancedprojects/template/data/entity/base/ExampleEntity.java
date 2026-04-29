package com.enhancedprojects.template.data.entity.base;

import com.enhancedprojects.enhancedspigot.data.repository.entity.AbstractDataEntity;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;

@DatabaseTable(tableName = "es_template") @Getter @Setter @AllArgsConstructor @NoArgsConstructor public class ExampleEntity extends AbstractDataEntity<UUID> {
	@DatabaseField(id = true) private UUID id;

	@Override
	public UUID getKey() {
		return this.id;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		ExampleEntity that = (ExampleEntity) o;
		return Objects.equals(id, that.id);
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(id);
	}
}
