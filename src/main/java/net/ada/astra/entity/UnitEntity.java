package net.ada.astra.entity;

import java.sql.Timestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data
public class UnitEntity {

	@Id
	Long id;
	Timestamp created_at;
	
}
