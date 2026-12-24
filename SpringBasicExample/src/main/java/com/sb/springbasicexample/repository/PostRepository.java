package com.sb.springbasicexample.repository;

import com.sb.springbasicexample.entities.PostEntities;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PostRepository extends JpaRepository<PostEntities,Long> {
}
