package com.koushik.cruddemo;

import com.koushik.cruddemo.dao.AppDAO;
import com.koushik.cruddemo.entity.*;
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

			//createCourseAndStudents(appDAO);

			//findCourseAndStudents(appDAO);

			//findStudentAndCourses(appDAO);

			addMoreCoursesForStudents(appDAO);

			//deleteCourse(appDAO);

			//deleteStudent(appDAO);
		};
	}

	private void deleteStudent(AppDAO appDAO) {
		int theId=2;

		System.out.println("Removing student : "+theId);

		appDAO.deleteStudentById(theId);

		System.out.println("DONE");
	}

	private void addMoreCoursesForStudents(AppDAO appDAO) {
		int theId=3;

		Student tempStudent=appDAO.findStudentAndCoursesByStudentId(theId);

		Course tempCourse1=new Course("How to hit sixes");

		tempStudent.addCourse(tempCourse1);

		System.out.println("updating...."+tempStudent);
		System.out.println("associated courses "+tempStudent.getCourses());

		System.out.println("DONE");
	}

	private void findStudentAndCourses(AppDAO appDAO) {
		int theId=2;

		Student tempStudent = appDAO.findStudentAndCoursesByStudentId(theId);

		System.out.println("Loaded Student: "+tempStudent);
		System.out.println("Courses: "+tempStudent.getCourses());

		System.out.println("DONE");
	}

	private void findCourseAndStudents(AppDAO appDAO) {
		int theId=10;

		Course tempCourse= appDAO.findCourseAndStudentsByCourseId(theId);

		System.out.println("Loaded course: "+tempCourse);
		System.out.println("Students: "+tempCourse.getStudents());

		System.out.println("DONE");
	}

	private void createCourseAndStudents(AppDAO appDAO) {

		Course tempCourse=new Course("spring boot basics");

		Student tempStudent1=new Student("Koushik","pardiv","jkpardiv@gmail.com");
		Student tempStudent2=new Student("rohit","shana","shana@gmail.com");

		tempCourse.addStudent(tempStudent1);
		tempCourse.addStudent(tempStudent2);

		System.out.println("Saving the course: "+tempCourse);

		System.out.println("associated students : "+tempCourse.getStudents());

		appDAO.save(tempCourse);

		System.out.println("DONE");
	}

	private void deleteCourseAndReviews(AppDAO appDAO) {

		int theId=10;

		System.out.println("Delete Course id: "+theId);

		appDAO.deleteCourseById(theId);
	}

	private void retrieveCourseAndReviews(AppDAO appDAO) {

		int theId = 10;

		Course tempCourse = appDAO.findCourseAndReviewsByCourseId(theId);

		System.out.println(tempCourse);

		System.out.println(tempCourse.getReviews());

		System.out.println("DONE");
	}

	private void createCourseAndReviews(AppDAO appDAO) {

		Course tempCourse = new Course("How to learn Spring boot");

		tempCourse.addReview(new Review("Great Course"));
		tempCourse.addReview(new Review("Nice Course to learn"));
		tempCourse.addReview(new Review("Waste of time and money"));



		System.out.println("Saving Course : ");
		System.out.println(tempCourse);
		System.out.println(tempCourse.getReviews());

		appDAO.save(tempCourse);

		System.out.println("Done");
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
