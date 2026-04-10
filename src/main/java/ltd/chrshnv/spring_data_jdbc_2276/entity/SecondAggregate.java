package ltd.chrshnv.spring_data_jdbc_2276.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("second_aggregate")
public class SecondAggregate {


	@Id
	@Column("id")
	private Long id;

	private AggregateReference<FirstAggregate, FirstAggregateId> firstAggregate;

	public SecondAggregate(AggregateReference<FirstAggregate, FirstAggregateId> firstAggregate) {
		this.firstAggregate = firstAggregate;
	}

	public AggregateReference<FirstAggregate, FirstAggregateId> getFirstAggregate() {
		return firstAggregate;
	}

	public void setFirstAggregate(AggregateReference<FirstAggregate, FirstAggregateId> firstAggregate) {
		this.firstAggregate = firstAggregate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
}
