package com.example.aisiz.controller;

import com.example.aisiz.entity.Config;
import com.example.aisiz.service.ConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("config")
@RequiredArgsConstructor
public class ConfigController {

	private final ConfigService configService;

	@PostMapping(value = "save",consumes = MediaType.APPLICATION_JSON_VALUE)
	private ResponseEntity save(@RequestBody Config config){
		return ResponseEntity.status(HttpStatus.OK).body(configService.save(config));
	}

}
