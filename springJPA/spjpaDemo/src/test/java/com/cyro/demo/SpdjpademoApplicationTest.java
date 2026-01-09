package com.cyro.demo;

import com.cyro.demo.models.Course;
import com.cyro.demo.models.Order;
import com.cyro.demo.models.User;
import com.cyro.demo.repo.CourseRepo;
import com.cyro.demo.repo.OrderRepo;
import com.cyro.demo.repo.UserRepo;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;

import java.util.List;
import java.util.Set;

@SpringBootTest
class SpdjpademoApplicationTest {

	@Autowired
	private  UserRepo userRepository;

	@Autowired
	private OrderRepo orderRepository;

	@Autowired
	private CourseRepo courseRepo;

	@Test
	void contextLoads() {
		List<User> seedUsers = List.of(
				User.builder().name("Ronit Raj").email("ronit.raj@example.com").password("pass123").country("India").build(),
				User.builder().name("Amit Singh").email("amit.singh@example.com").password("password1").country("India").build(),
				User.builder().name("Emma Watson").email("emma.watson@example.com").password("emmaPass!").country("UK").build(),
				User.builder().name("John Doe").email("john.doe@example.com").password("johnDoe2026").country("USA").build(),
				User.builder().name("Liam Smith").email("liam.smith@example.com").password("liam#123").country("Canada").build(),
				User.builder().name("Sophia Brown").email("sophia.brown@example.com").password("sophia$2026").country("Australia").build(),
				User.builder().name("Michael Johnson").email("michael.johnson@example.com").password("mike!Pass").country("USA").build(),
					User.builder().name("Olivia Davis").email("olivia.davis@example.com").password("oliviaD_1").country("New Zealand").build(),
					User.builder().name("Noah Wilson").email("noah.wilson@example.com").password("noah1234").country("UK").build(),
				User.builder().name("Ava Martinez").email("ava.martinez@example.com").password("avaPass#10").country("Mexico").build()
		);

		userRepository.saveAll(seedUsers);
	}

	@Test
	@Transactional
	@Commit
	void testUsers(){

//		Order order1 = Order.builder().name("Keyboard").qty(2).price(23.00).build();
//		Order order2 = Order.builder().name("Mouse").qty(3).price(79.00).build();
//
//		User user1 = userRepository.findById(1L).orElseThrow();
//		User user2 = userRepository.findById(2L).orElseThrow();
//
//		user1.addOrder(order1);
//		user2.addOrder(order2);
//		userRepository.saveAll(List.of(user1,user2));

		userRepository.deleteById(2L);

//		List<Order> orders = user1.getOrders();
//		for(Order o : orders){
//			System.out.println(o);
//		}
//		Order save1 = orderRepository.save(order1);
//		User save = userRepository.save(user1);

//		user1.addOrder(order1);
//		user2.addOrder(order2);
//
//		userRepository.save(user1);
//		userRepository.save(user2);


		// Assign orders to user1 and user2
//		user1.addOrder(order1);
//		user2.addOrder(order2);
//
//		// Save users; due to CascadeType.ALL, orders will be saved automatically
//		userRepository.save(user1);
//		userRepository.save(user2);
//
//		userRepository.flush();

	}


	@Test
	void addUser(){

		User newUser = User.builder().name("Ava Max").country("UK").password("ava123").email("ava@mail.com").build();
		userRepository.save(newUser);

		return;
	}

	@Test
	@Transactional
	@Commit
	void test(){
		User user = userRepository.findByName("Noah Wilson").get(0);
		User user2 = userRepository.findByName("Ava Martinez").get(0);

		Course course1 = Course.builder().name("Java Programming").duration(3).build();
		Course course2 = Course.builder().name("Spring Boot").duration(5).build();
		Course course3 = Course.builder().name("Hibernate ORM").duration(7).build();

//		Course course1 = Course.builder()
//		course1.setName("Java Programming");
//		course1.setDuration(40); // duration in hours
//
//		Course course2 = new Course();
//		course2.setName("Spring Boot");
//		course2.setDuration(30);
//
//		Course course3 = new Course();
//		course3.setName("Hibernate ORM");
//		course3.setDuration(25);

//
//		user.enroll(course1);
		user.enroll(course2);
		user2.enroll(course3);

		courseRepo.saveAll(List.of(course1, course2, course3));

		userRepository.saveAll(List.of(user,user2));
//
	}

	@Test
	@Transactional
	void courseTest(){
		List<Course> courses =  courseRepo.findByName("Spring Boot");




//		for (User user : javaProgramming.getUsers()) {
//			System.out.println(user.getName());
//		}

	}

}
