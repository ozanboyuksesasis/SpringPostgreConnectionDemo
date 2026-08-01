package com.example.aisiz.repository;

import com.example.aisiz.entity.Config;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConfigRepository extends JpaRepository<Config,Long> {
	boolean existsByName(String name);
}
