package com.npst.graphql.practice.repo;

import com.npst.graphql.practice.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {}
