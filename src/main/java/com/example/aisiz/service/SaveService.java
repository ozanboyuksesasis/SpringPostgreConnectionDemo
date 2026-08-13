package com.example.aisiz.service;

import com.example.aisiz.entity.Config;
import com.example.aisiz.repository.ConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SaveService {
	private final ConfigRepository configRepository;

	public void saveTxSiz(){
		Config config = new Config();
		config.setName("TX");
		configRepository.save(config);
		throw new RuntimeException();
	}

	@Transactional
	public void saveTxli(){
		Config config = new Config();
		config.setName("TX");
		configRepository.save(config);
		throw new RuntimeException();
	}
}
