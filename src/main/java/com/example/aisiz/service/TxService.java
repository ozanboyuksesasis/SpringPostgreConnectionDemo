package com.example.aisiz.service;

import com.example.aisiz.entity.Config;
import com.example.aisiz.repository.ConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TxService {
	private final ConfigRepository configRepository;
	private final SaveService saveService;

	@Transactional//başka bir sınıf içindeki transactional ile anote edilmiş bir methodın fırlattıgı hata catch ile yakalansa dahi rollback ediyor.
	//ama aynı örnek aynı sınıf içinde iken commit etti (txRollback4 methodu örneğinde olduğu gibi)
	public void txRollback() {
		try {
			saveService.saveTxli();
		}catch (RuntimeException runtimeException){
			runtimeException.printStackTrace();
		}
	}

	@Transactional(rollbackFor = Exception.class)//rollback for sayesinde txRollback6 dakinden farklı olarak commit etmez rollback eder
	public void txRollback7() throws Exception {
		Config config = new Config();
		config.setName("TX");
		configRepository.save(config);
		throw new Exception("");
	}

	@Transactional//consoleda hatayı görsek dahi commit eder. Yani Exception throw edildiğinde RunTimeExceptindan farklı olarak commit ediyor
	public void txRollback6() throws Exception {
		Config config = new Config();
		config.setName("TX");
		configRepository.save(config);
		throw new Exception("");
	}

	@Transactional//rollback, fırlatılan RuntimeException yakalanıp tekrar throw edilirse
	public void txRollback5(){
		try {
			Config config = new Config();
			config.setName("TX");
			configRepository.save(config);
			throw new RuntimeException("");
		}catch (RuntimeException runtimeException){
			runtimeException.printStackTrace();
			throw runtimeException;
		}
	}

	@Transactional//commit eder, hata catchle yutuldugu için
	public void txRollback4(){
		try {
			save3();
		}catch (RuntimeException runtimeException){
			runtimeException.printStackTrace();
		}
	}

	@Transactional
	public void save3(){
		Config config = new Config();
		config.setName("TX");
		configRepository.save(config);
		throw new RuntimeException("");
	}

	@Transactional//commit eder
	public void txRollback3(){
		try {
			save();
		}catch (RuntimeException runtimeException){
			runtimeException.printStackTrace();
		}
	}

	private void save(){
		Config config = new Config();
		config.setName("TX");
		configRepository.save(config);
		throw new RuntimeException("");
	}

	@Transactional//commit eder,hata catchle yutuldugu için
	public void txRollback2(){
		try {
			Config config = new Config();
			config.setName("TX");
			configRepository.save(config);
			throw new RuntimeException("");
		}catch (RuntimeException runtimeException){
			runtimeException.printStackTrace();
		}
	}

	@Transactional//rollback olur
	public void txRollback1(){
		Config config = new Config();
		config.setName("TX");
		configRepository.save(config);
		throw new RuntimeException("");
	}

}