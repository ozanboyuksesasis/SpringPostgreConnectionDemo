package com.example.aisiz.service;

import com.example.aisiz.entity.Config;
import com.example.aisiz.exception.BusinessException;
import com.example.aisiz.exception.ResourceConflictException;
import com.example.aisiz.repository.ConfigRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConfigService {

	private final ConfigRepository configRepository;

	public Config save(Config config){

		if (config == null || StringUtils.isEmpty(config.getName())){
			throw new BusinessException("Config adı boş olamaz.");
		}

		if (configRepository.existsByName(config.getName())){
			throw new ResourceConflictException("Config adı zaten kayıtlı.");
		}

		return configRepository.save(config);
	}

}
