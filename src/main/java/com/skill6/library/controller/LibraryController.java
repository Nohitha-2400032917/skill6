package com.skill6.library.controller;

import java.util.*;

import org.springframework.web.bind.annotation.*;

import com.skill6.library.model.Book;

@RestController
public class LibraryController {

    List<Book> list = new ArrayList<>();

    // 1 welcome
    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to Online Library";
    }

    // 2 count
    @GetMapping("/count")
    public int count(){
        return 100;
    }

    // 3 price
    @GetMapping("/price")
    public double price(){
        return 499.50;
    }

    // 4 books list
    @GetMapping("/books")
    public List<String> books(){
        return Arrays.asList("Java","Spring","Python","DBMS");
    }

    // 5 path variable
    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id){
        return "Showing book details for ID = " + id;
    }

    // 6 request param
    @GetMapping("/search")
    public String search(@RequestParam String title){
        return "Searching book: " + title;
    }

    // 7 author
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name){
        return "Books written by " + name;
    }

    // 8 addbook POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book b){
        list.add(b);
        return "Book added successfully";
    }

    // 9 viewbooks
    @GetMapping("/viewbooks")
    public List<Book> viewBooks(){
        return list;
    }
}