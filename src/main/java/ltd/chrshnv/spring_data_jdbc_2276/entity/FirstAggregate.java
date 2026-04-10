package ltd.chrshnv.spring_data_jdbc_2276.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("first_aggregate")
public class FirstAggregate {

	@Id
	private FirstAggregateId id;

	public FirstAggregate(FirstAggregateId id) {
		this.id = id;
	}

	public FirstAggregateId getId() {
		return id;
	}

	public void setId(FirstAggregateId id) {
		this.id = id;
	}
}
