package ltd.chrshnv.spring_data_jdbc_2276;

import ltd.chrshnv.spring_data_jdbc_2276.entity.FirstAggregateId;
import ltd.chrshnv.spring_data_jdbc_2276.entity.SecondAggregate;
import ltd.chrshnv.spring_data_jdbc_2276.entity.SecondAggregateRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jdbc.core.mapping.AggregateReference;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SpringDataJdbc2276ApplicationTests {

	@Autowired
	private SecondAggregateRepository secondAggregateRepository;

	@Test
	void contextLoads() {
	}


	@Test
	void should_crash() {
		FirstAggregateId idx = new FirstAggregateId("test-string", 10L);

		List<SecondAggregate> result = secondAggregateRepository.findByFirstAggregateIn(List.of(AggregateReference.to(idx)));
		assertTrue(result.isEmpty());
	}
}
