package com.drill.currencyexchangeapp.Repository;
import com.drill.currencyexchangeapp.Entity.Rate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RateRepository extends JpaRepository<Rate, Long> {
    @Query("From Rate r where (:currency is null or r.currency = :currency)")
    Rate findByName(@Param("currency") String currency);
}
