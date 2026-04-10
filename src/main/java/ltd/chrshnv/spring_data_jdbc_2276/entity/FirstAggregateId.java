package ltd.chrshnv.spring_data_jdbc_2276.entity;

import org.springframework.data.relational.core.mapping.Column;

public record FirstAggregateId(
	@Column("id_string") String idString,
	@Column("id_long") Long idLong
) {
}
