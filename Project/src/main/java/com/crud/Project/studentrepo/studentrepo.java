package com.crud.Project.studentrepo;

import com.crud.Project.Model.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface studentrepo extends JpaRepository<student,Integer> {


}
