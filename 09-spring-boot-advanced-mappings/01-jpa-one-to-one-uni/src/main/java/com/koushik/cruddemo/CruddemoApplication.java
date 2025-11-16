package com.koushik.cruddemo;

import com.koushik.cruddemo.dao.AppDAO;
import com.koushik.cruddemo.entity.Instructor;
import com.koushik.cruddemo.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}
	@Bean
	public CommandLineRunner commandLineRunner(AppDAO appDAO){
		return runner -> {
			//createInstructor(appDAO);

			//findInstructor(appDAO);

			deleteInstructor(appDAO);
		};
	}

	private void deleteInstructor(AppDAO appDAO) {
		int theId=1;
		System.out.println("Deleting instructor id: "+theId);

		appDAO.deleteInstructorById(theId);

		System.out.println("Done!");
	}

	private void findInstructor(AppDAO appDAO) {
		int theId=1;
		System.out.println("Finding instructor id: "+theId);

		Instructor tempInstructor=appDAO.findInstructorById(theId);

		System.out.println("tempInstructor : "+tempInstructor);
		System.out.println("Associated instructorDetail : "+tempInstructor.getInstructorDetail());
	}

	private void createInstructor(AppDAO appDAO) {

		/*
		Instructor tempInstructor=new Instructor("koushik","pardiv","jkpardiv@gmail.com");

		InstructorDetail tempInstructorDetail=new InstructorDetail("http://www.luv2code.com","Luv 2 Code");


		 */
		Instructor tempInstructor=new Instructor("shana","rohit","shana@gmail.com");

		InstructorDetail tempInstructorDetail=new InstructorDetail("https://www.youtube.com/@MumbaiIndians","Hitting sixes for fun");

		tempInstructor.setInstructorDetail(tempInstructorDetail);

		System.out.println("Saving instructor "+tempInstructor);
		appDAO.save(tempInstructor);

		System.out.println("DONE");
	}
}
