package net.ada.astra.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="wtt_tasks")
@Data
public class WttTask extends UnitEntity {
	
}
