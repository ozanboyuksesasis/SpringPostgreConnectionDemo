package com.example.aisiz.controller;

import com.example.aisiz.config.ConnectionMetricsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@RestController
@RequestMapping("/api/connection-demo")
public class ConnectionDemoController {

	private final DataSource dataSource;
	private final ConnectionMetricsService metricsService;

	public ConnectionDemoController(DataSource dataSource, ConnectionMetricsService metricsService) {
		this.dataSource = dataSource;
		this.metricsService = metricsService;
	}

	// 1. SENARYO: Doğru ve Güvenli Bağlantı Yönetimi (Best Practice)
	@GetMapping("/safe")
	public ResponseEntity<String> safeConnection() {
		metricsService.logPoolStatus("Güvenli İşlem Öncesi");

		// try-with-resources sayesinde connection, statement ve rs otomatik kapanır (close() tetiklenir)
		try (Connection connection = dataSource.getConnection();
			 PreparedStatement statement = connection.prepareStatement("SELECT 1");
			 ResultSet resultSet = statement.executeQuery()) {

			if (resultSet.next()) {
				// Burada veri tabanı işlemi yapılıyor
				Thread.sleep(1000); // İşlemin sürmesini simüle ediyoruz
			}
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Hata: " + e.getMessage());
		}

		metricsService.logPoolStatus("Güvenli İşlem Sonrası (Bağlantı havuza geri döndü)");
		return ResponseEntity.ok("İşlem başarıyla tamamlandı ve bağlantı havuza bırakıldı.");
	}

	// 2. SENARYO: Tehlikeli Bağlantı Sızıntısı (Connection Leak)
	@GetMapping("/leak")
	public ResponseEntity<String> leakConnection() {
		metricsService.logPoolStatus("Sızıntı Öncesi");

		try {
			// Bağlantı el ile açıldı ancak close() metodu çağrılmadı!
			Connection connection = dataSource.getConnection();
			PreparedStatement statement = connection.prepareStatement("SELECT 1");
			statement.executeQuery();

			// connection.close(); -> UNUTULDU!

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Hata: " + e.getMessage());
		}

		metricsService.logPoolStatus("Sızıntı Sonrası (Bağlantı açık kaldı!)");
		return ResponseEntity.ok("UYARI: Bir bağlantı kapatılmadı ve havuzda esir kaldı!");
	}
}

