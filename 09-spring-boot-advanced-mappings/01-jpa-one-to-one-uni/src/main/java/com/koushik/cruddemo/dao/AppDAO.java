package com.koushik.cruddemo.dao;

import com.koushik.cruddemo.entity.Instructor;
import com.koushik.cruddemo.entity.InstructorDetail;

public interface AppDAO {

    void save(Instructor theInstructor);

    Instructor findInstructorById(int theId);

    void deleteInstructorById(int theId);

    
}
