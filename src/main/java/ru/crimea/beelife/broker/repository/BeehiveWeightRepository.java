package ru.crimea.beelife.broker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.crimea.beelife.broker.model.BeehiveWeight;

@Repository
public interface BeehiveWeightRepository extends JpaRepository<BeehiveWeight, Long> {


}
