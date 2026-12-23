package com.example.library.book;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.library.book.dto.BookResponse;
import com.example.library.book.dto.CreateBookRequest;

@Service
public class BookService {
    private final BookRepository bookrepository;
    BookService(BookRepository bookrepository ){
        this.bookrepository=bookrepository;
    }
    @Transactional
    public BookResponse create(CreateBookRequest request){
        if (bookrepository.existsByIsbn(request.isbn())){
            throw new IllegalArgumentException("The book is already exsist");
        }
        Book book = new Book(request.title(),request.author(),request.isbn(),request.totalCopies());
        Book saved = bookrepository.save(book);

        return new BookResponse(saved.getId(),saved.getAuthor(),saved.getTitle(),saved.getAvailableCopies(),saved.getTotalCopies(),saved.getIsbn());
       
        
    }
   
    public BookResponse getById(Long Id){
        Book book = bookrepository.findById(Id)
            .orElseThrow(() -> new NoSuchElementException("Book not found"));
        return new BookResponse(book.getId(),book.getAuthor(),book.getTitle(),book.getAvailableCopies(),book.getTotalCopies(),book.getIsbn());
    }
}
