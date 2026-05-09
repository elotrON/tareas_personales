package com.example.tareasPersonales;

import com.example.tareasPersonales.model.Request;
import com.example.tareasPersonales.model.Response;
import com.example.tareasPersonales.service.TareaService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TareasPersonalesApplicationTests {


	TareaService service;

	@Test
	void contextLoads() {
	}

	@Test
	void testCrear(){

		Request request = new Request();
		request.setContenido("contenido");
		request.setTitulo("titulo");
		Response response = service.crearTarea(request);

		Assertions.assertEquals("contenido", response.getContenido());
		Assertions.assertEquals("titulo", response.getTitulo());
	}

}
