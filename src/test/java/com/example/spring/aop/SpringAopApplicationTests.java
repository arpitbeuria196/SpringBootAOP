package com.example.spring.aop;

import com.example.spring.aop.service.ShipmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAopApplicationTests {

	@Autowired ShipmentService shipmentService;

	@Test
	void appTestOrderPackage() {
		String res = shipmentService.orderPackage(4L);

	}

	@Test
	void appTestTrackPackage() {
		String res = shipmentService.trackPackage(4L);

	}
}