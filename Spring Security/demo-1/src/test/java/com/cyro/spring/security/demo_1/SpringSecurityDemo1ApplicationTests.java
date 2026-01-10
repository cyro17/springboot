package com.cyro.spring.security.demo_1;

import com.cyro.spring.security.demo_1.repository.UserRepo;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;

@SpringBootTest
class SpringSecurityDemo1ApplicationTests {

	@Autowired
	private UserRepo userRepo;

	@Test
	@Transactional
	@Commit
	void contextLoads() {
//		userRepo.delete(userRepo.findByUserName("admin"));

	}

}
