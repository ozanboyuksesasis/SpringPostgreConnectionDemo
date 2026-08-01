package com.example.aisiz.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class DatabaseConnectionChecker implements CommandLineRunner {

	private static final Logger logger = LoggerFactory.getLogger(DatabaseConnectionChecker.class);
	private final DataSource dataSource;

	// Constructor Injection ile DataSource nesnesini alıyoruz
	public DatabaseConnectionChecker(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	@Override
	public void run(String... args) {
		logger.info("Veri tabanı bağlantısı test ediliyor...");
		// ANSI Renk Kodları
		String YESIL = "\u001B[32m";
		String RESET = "\u001B[0m"; // Rengin sonraki satırlara taşmasını önler

		// try-with-resources kullanımı bağlantının otomatik kapatılmasını sağlar
		try (Connection connection = dataSource.getConnection()) {
			if (connection != null && !connection.isClosed()) {
				logger.info("{}🟢 BAŞARILI: PostgreSQL veri tabanına sorunsuz bağlanıldı!{}", YESIL, RESET);
				logger.info("{}Bağlantı Adresi: {}", YESIL,connection.getMetaData().getURL(),RESET);
				logger.info("{}Veri Tabanı Ürünü: {}", YESIL,connection.getMetaData().getDatabaseProductName(),RESET);
			}
		} catch (Exception e) {
			logger.error("🔴 HATA: Veri tabanına bağlanılamadı! Lütfen ayarlarınızı kontrol edin.", e);
		}
	}
}

