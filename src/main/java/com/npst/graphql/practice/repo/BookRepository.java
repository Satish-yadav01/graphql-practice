package com.npst.graphql.practice.repo;

import com.npst.graphql.practice.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {}