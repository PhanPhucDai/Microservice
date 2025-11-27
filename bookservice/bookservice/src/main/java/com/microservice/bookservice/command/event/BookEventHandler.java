package com.microservice.bookservice.command.event;

import com.microservice.bookservice.command.data.Book;
import com.microservice.bookservice.command.data.BookRepository;
import lombok.AllArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class BookEventHandler {
    private BookRepository bookRepository;

    @EventHandler
    public void on(BookCreateEvent event) {
        Book book= new Book();
        BeanUtils.copyProperties(event, book);
        bookRepository.save(book);
    }

    @EventHandler
    public void on(BookUpdatedEvent event) {
        System.out.println("mã"+event.getId());
        Optional<Book> oldBook= bookRepository.findById(event.getId());
        if(oldBook.isPresent()){
            Book book = oldBook.get();
            book.setAuthor(event.getAuthor());
            book.setName(event.getName());
            book.setReady(event.isReady());
            bookRepository.save(book);
        }
    }

    @EventHandler
    public void on(BookDeleteEvent event) {
        Optional<Book> oldBook= bookRepository.findById(event.getId());
        oldBook.ifPresent(book -> bookRepository.delete(book));
    }
}
