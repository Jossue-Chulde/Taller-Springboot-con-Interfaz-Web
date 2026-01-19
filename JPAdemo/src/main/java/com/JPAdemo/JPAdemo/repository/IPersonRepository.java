package com.JPAdemo.JPAdemo.repository;

import com.JPAdemo.JPAdemo.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPersonRepository  extends JpaRepository <Person, Long> {

}
