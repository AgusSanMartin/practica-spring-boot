package Sanma.practica.controllers;

import org.springframework.stereotype.Controller;

import Sanma.practica.services.BookService;
import ch.qos.logback.core.model.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller 
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    public String getBooks(Model model) {
        model.addAttribute("books", bookService.findAll());

        return "books";
    }
}
