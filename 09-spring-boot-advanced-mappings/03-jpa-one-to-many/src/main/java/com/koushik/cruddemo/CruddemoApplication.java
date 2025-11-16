package com.koushik.cruddemo;

import com.koushik.cruddemo.dao.AppDAO;
import com.koushik.cruddemo.entity.Course;
import com.koushik.cruddemo.entity.Instructor;
import com.koushik.cruddemo.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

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

			//deleteInstructor(appDAO);

			//findInstructorDetail(appDAO);

			//deleteInstructorDetail(appDAO);

			//createInstructorWithCourses(appDAO);
			
			//findInstructorWithCourses(appDAO);

			//findCoursesForInstructor(appDAO);

			//findInstructorWithCoursesJoinFetch(appDAO);

			//updateInstrutor(appDAO);

			//updateCourse(appDAO);

			//deleteInstructor(appDAO);

			deleteCourse(appDAO);
		};
	}

	private void deleteCourse(AppDAO appDAO) {
		int theId=10;
		System.out.println("Deleting Course : "+theId);

		appDAO.deleteCourseById(theId);

		System.out.println("DONE");
	}

	private void updateCourse(AppDAO appDAO) {

		int theId = 10;

		System.out.println("Finding Course id: "+theId);

		Course tempCourse=appDAO.findCourseById(theId);

		System.out.println("Update course id: "+theId);

		tempCourse.setTitle("Be yourselves");

		appDAO.update(tempCourse);

		System.out.println("DONE");
	}

	private void updateInstructor(AppDAO appDAO) {
		int theId=1;

		System.out.println("Finding instructor id: "+theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);

		System.out.println("Updating instructor id: "+theId);
		tempInstructor.setLastName("Test");

		appDAO.update(tempInstructor);

		System.out.println("DONE");
	}

	private void findInstructorWithCoursesJoinFetch(AppDAO appDAO) {

		int theId=1;

		System.out.println("Finding instructor id: "+theId);

		Instructor tempInstructor =appDAO.findInstructorByIdJoinFetch(theId);

		System.out.println("tempInstructor: "+tempInstructor);

		System.out.println("the associated courses: "+tempInstructor.getCourses());

		System.out.println("DONE");

	}

	private void findCoursesForInstructor(AppDAO appDAO) {
		int theId=1;
		System.out.println("Finding instructor id: "+theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);

		System.out.println("tempInstructor: "+tempInstructor);

		System.out.println("Find courses for this id : "+theId);

		List<Course> courses=appDAO.findCoursesByInstructorId(theId);

		tempInstructor.setCourses(courses);

		System.out.println("the associated courses: "+tempInstructor.getCourses());

		System.out.println("Done!");
	}

	private void findInstructorWithCourses(AppDAO appDAO) {

		int theId=1;
		System.out.println("Finding instructor id: "+theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);

		System.out.println("tempInstructor: "+tempInstructor);
		System.out.println("The associated courses: "+tempInstructor.getCourses());

		System.out.println("DONE");
	}

	private void createInstructorWithCourses(AppDAO appDAO) {
		Instructor tempInstructor = new Instructor("shana","public","shana.public@gmail.com");

		InstructorDetail tempInstructorDetail=new InstructorDetail("https://www.youtube.com","Hitman for the world");

		tempInstructor.setInstructorDetail(tempInstructorDetail);

		Course tempCourse1 = new Course("How to hit sixes");

		Course tempCourse2 = new Course("Hitting double centuries in limited overs format");

		tempInstructor.add(tempCourse1);

		tempInstructor.add(tempCourse2);

		System.out.println("Saving Instructor : "+tempInstructor);
		System.out.println("The Courses: "+tempInstructor.getCourses());
		appDAO.save(tempInstructor);

		System.out.println("DONE");
	}

	private void deleteInstructorDetail(AppDAO appDAO) {
		int theId=3;

		System.out.println("Deleting instructor detail : "+theId);

		appDAO.deleteInstructorDetailById(theId);

		System.out.println("DONE");
	}

	private void findInstructorDetail(AppDAO appDAO) {

		int theId=2;

		InstructorDetail tempInstructorDetail = appDAO.findInstructorDetailById(theId);

		System.out.println("tempInstructorDetail: "+tempInstructorDetail);

		System.out.println("the associated instructor : "+tempInstructorDetail.getInstructor());

		System.out.println("DONE");
	}



	private void deleteInstructor(AppDAO appDAO) {
		int theId = 1;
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
