package com.example.aisiz.config;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import javax.sql.DataSource;

@Service
public class ConnectionMetricsService {

	private static final Logger logger = LoggerFactory.getLogger(ConnectionMetricsService.class);
	private final HikariDataSource hikariDataSource;

	public ConnectionMetricsService(DataSource dataSource) {
		// Spring'in varsayılan DataSource nesnesini HikariDataSource'a cast ediyoruz
		this.hikariDataSource = (HikariDataSource) dataSource;
	}

	public void logPoolStatus(String actionName) {
		HikariPoolMXBean poolProxy = hikariDataSource.getHikariPoolMXBean();
		if (poolProxy != null) {
			logger.info("--- [Havuz Durumu: {}] ---", actionName);
			logger.info("Aktif (Kullanımda) Bağlantı: {}", poolProxy.getActiveConnections());
			logger.info("Boşta (Hazır) Bağlantı: {}", poolProxy.getIdleConnections());
			logger.info("Sıra Bekleyen İstek Sayısı: {}", poolProxy.getThreadsAwaitingConnection());
			logger.info("----------------------------------------");
		}
	}
}
