package com.air;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

@SpringBootApplication
public class SpringMongoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringMongoApplication.class, args);
	}

	@Bean
	CommandLineRunner runner(StudentRepository repository, MongoTemplate mongoTemplate) {
		return args -> {
			Address address = new Address("indonesia", "bogor", "16360");
			String email = "ahmad@gmail.com";

			Student student = new Student();
			student.setFirstName("Ahmad");
			student.setLastName("Ihsan");
			student.setEmail(email);
			student.setGender(Gender.MALE);
			student.setAddress(address);
			student.setFavoriteSubjects(List.of("computer science", "religius"));
			student.setTotalSpentInBooks(BigDecimal.TEN);
			student.setCreated(LocalDateTime.now());

			// 1. query with mongo template

			// Query query = new Query();
			// query.addCriteria(Criteria.where("email").is(email));

			// List<Student> students = mongoTemplate.find(query, Student.class);;

			// if(students.size() > 1) {
			// throw new IllegalArgumentException("found many student with email " + email);
			// }

			// if(students.isEmpty()) {
			// System.out.println("inserting student : " + student.getFirstName());
			// repository.insert(student);
			// } else {
			// throw new IllegalArgumentException("student with email " + email + " already
			// exixst");
			// }
			// -----------------------

			// 2. query with repository
			repository.findStudentByEmail(email)
					.ifPresentOrElse(s -> {
						throw new IllegalArgumentException("student with email " + email + " already exixst");
					}, () -> {
						System.out.println("inserting student : " + student.getFirstName());
						repository.insert(student);
					});

		};
	}

}
