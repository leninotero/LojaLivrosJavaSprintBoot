package com.loja_livros.lojalivros;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = {
	"spring.datasource.url=jdbc:h2:mem:lojalivros;DB_CLOSE_DELAY=-1",
	"spring.datasource.driver-class-name=org.h2.Driver",
	"spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
	"spring.jpa.hibernate.ddl-auto=create-drop"
})
class LojalivrosApplicationTests {

	@LocalServerPort
	private int port;

	@Test
	void contextLoads() {
	}

	@Test
	void apiDocsAreAvailableWithoutAuthentication() throws Exception {
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("http://localhost:" + port + "/v3/api-docs"))
				.GET()
				.build();
		HttpResponse<String> response = HttpClient.newHttpClient()
				.send(request, HttpResponse.BodyHandlers.ofString());

		org.junit.jupiter.api.Assertions.assertEquals(200, response.statusCode());
		org.junit.jupiter.api.Assertions.assertTrue(response.headers()
				.firstValue("Content-Type").orElse("").contains("application/json"));
		org.junit.jupiter.api.Assertions.assertTrue(response.body().contains("\"openapi\""));
		org.junit.jupiter.api.Assertions.assertTrue(response.body().contains("\"paths\""));
	}

	@Test
	void actuatorHealthIsAvailableWithoutAuthentication() throws Exception {
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("http://localhost:" + port + "/actuator/health"))
				.GET()
				.build();
		HttpResponse<String> response = HttpClient.newHttpClient()
				.send(request, HttpResponse.BodyHandlers.ofString());

		org.junit.jupiter.api.Assertions.assertEquals(200, response.statusCode());
		org.junit.jupiter.api.Assertions.assertTrue(response.body().contains("\"status\":\"UP\""));
	}

}
