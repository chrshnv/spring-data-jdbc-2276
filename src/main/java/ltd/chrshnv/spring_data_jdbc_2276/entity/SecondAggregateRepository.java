package ltd.chrshnv.spring_data_jdbc_2276.entity;

import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Collection;
import java.util.List;

public interface SecondAggregateRepository extends ListCrudRepository<SecondAggregate, Long> {
	List<SecondAggregate> findByFirstAggregateIn(List<AggregateReference<FirstAggregate, FirstAggregateId>> firstAggregates);
}
