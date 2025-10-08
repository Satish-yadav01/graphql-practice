package com.npst.graphql.practice.controller;

import com.npst.graphql.practice.dto.ResponseData;
import com.npst.graphql.practice.entity.Author;
import com.npst.graphql.practice.entity.Book;
import com.npst.graphql.practice.repo.AuthorRepository;
import com.npst.graphql.practice.repo.BookRepository;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BookController {

    private static final String SUCCESS_CODE = "0";
    private static final String SUCCESS_MSG = "Success";
    private static final String FAILURE_CODE = "1";
    private static final String FAILURE_MSG = "FAILED";
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private static long tid=1;

    public BookController(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @QueryMapping
    public ResponseData allBooks() {
        return getAllBooks();
    }

    @QueryMapping
    public Book bookById(@Argument Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @MutationMapping
    public Book insertBook(@Argument String title, @Argument Long authorId) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    @MutationMapping
    public Author insertAuthor(@Argument String authorName) {
        Author author = Author.builder().name(authorName).build();
        return authorRepository.save(author);
    }

    private ResponseData getAllBooks() {
        try {
            List<Book> books = bookRepository.findAll();
            return successResponse(books);
        } catch (Exception e) {
            return failureResponse();
        }
    }

    private static ResponseData successResponse(Object books) {
        return ResponseData.builder()
                .tid(tid++)
                .statusCode(SUCCESS_CODE)
                .statusMsg(SUCCESS_MSG)
                .data(books)
                .build();
    }

    private static ResponseData failureResponse() {
        return ResponseData.builder()
                .tid(tid++)
                .statusCode(FAILURE_CODE)
                .statusMsg(FAILURE_MSG)
                .data(null)
                .build();
    }
}

