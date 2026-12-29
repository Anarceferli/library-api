package com.example.library.book;



import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.library.book.dto.BookResponse;
import com.example.library.book.dto.CreateBookRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BookController {
   private final BookService bookService;
   BookController(BookService bookService){
    this.bookService=bookService;

    
   }
   @ResponseStatus(HttpStatus.CREATED)
   @PostMapping
   public BookResponse create(@Valid @RequestBody CreateBookRequest request ){
        return bookService.create(request);
   }

   @GetMapping("/{Id}")
   public BookResponse getById(@Valid @PathVariable Long Id){
    return bookService.getById(Id);
   }
   @GetMapping
   public List<BookResponse> getAll(){
        return bookService.getAll();
        
   }
   @PutMapping("/{id}")
   public BookResponse update( @PathVariable Long id , @RequestBody @Valid CreateBookRequest request){
     return bookService.update(id , request);
   }
   @DeleteMapping("/{id}")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void delete(@PathVariable Long id){
     bookService.delete(id);
   }
}
