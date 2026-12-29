package com.example.library.book;

import java.util.ArrayList;
import java.util.List;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.library.book.dto.BookResponse;
import com.example.library.book.dto.CreateBookRequest;
import com.example.library.common.BusinessException;
import com.example.library.common.NotFoundException;
import com.example.library.loan.LoanRepository;

@Service
public class BookService {
    private final BookRepository bookrepository;
    private final LoanRepository loanRepository;
    BookService(BookRepository bookrepository , LoanRepository loanRepository){
        this.bookrepository=bookrepository;
        this.loanRepository=loanRepository;
    }
    @Transactional
    public BookResponse create(CreateBookRequest request){
        if (bookrepository.existsByIsbn(request.isbn())){
            throw new BusinessException("The book is already exist");
        }
        Book book = new Book(request.title(),request.author(),request.isbn(),request.totalCopies());
        Book saved = bookrepository.save(book);

        return new BookResponse(saved.getId(),saved.getAuthor(),saved.getTitle(),saved.getAvailableCopies(),saved.getTotalCopies(),saved.getIsbn());
       
        
    }
   
    public BookResponse getById(Long Id){
        Book book = bookrepository.findById(Id)
            .orElseThrow(() -> new NotFoundException("Book not found"));
        return new BookResponse(book.getId(),book.getAuthor(),book.getTitle(),book.getAvailableCopies(),book.getTotalCopies(),book.getIsbn());
    }
    public List<BookResponse> getAll(){
        List<Book> books = bookrepository.findAll();
        List<BookResponse> responses = new ArrayList<>();

        for (Book book : books) {
            responses.add(new BookResponse(book.getId(),book.getAuthor(),book.getTitle(),book.getAvailableCopies(),book.getTotalCopies(),book.getIsbn()));
        }

        return responses;
    }
    @Transactional
    public BookResponse update(Long id , CreateBookRequest request){
        Book book =  bookrepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Book not found"));
        if(!book.getIsbn().equals(request.isbn()) &&  bookrepository.existsByIsbn(request.isbn())){
            throw new BusinessException("Another book already has this ISBN");
        }
        int borrowed = book.getTotalCopies() - book.getAvailableCopies();
        if(request.totalCopies()<borrowed){
            throw new BusinessException("The total copies cannot be lower than the borrowed number");
        }
        book.setAuthor(request.author());
        book.setAvailableCopies(request.totalCopies()-borrowed);
        book.setTotalCopies(request.totalCopies());
        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        return new BookResponse(book.getId(),book.getAuthor(),book.getTitle(),book.getAvailableCopies(),book.getTotalCopies(),book.getIsbn());

    }
    @Transactional
    public void delete(Long id){
        Book book = bookrepository.findById(id)
         .orElseThrow(() -> new NotFoundException("The book is not found."));
         if(loanRepository.existsByBookId(id)){
            throw new BusinessException("The book cannot be deleted it has loan record.");
         }
         bookrepository.delete(book);

    }
}
