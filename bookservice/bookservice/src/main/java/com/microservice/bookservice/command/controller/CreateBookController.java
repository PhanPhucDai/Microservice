package com.microservice.bookservice.command.controller;

import com.microservice.bookservice.command.command.CreateBookCommand;
import com.microservice.bookservice.command.command.DeleteCommand;
import com.microservice.bookservice.command.command.UpdateBookCommand;
import com.microservice.bookservice.command.model.BookRequest;
import jakarta.validation.Valid;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/book")
public class CreateBookController {
    @Autowired
    private CommandGateway commandGateway;

    @PostMapping("")
    public String addBook(@Valid @RequestBody BookRequest bookRequest){
        CreateBookCommand createBookCommand =
                new CreateBookCommand(UUID.randomUUID().toString(), bookRequest.getName(), bookRequest.getAuthor(),true);
        return commandGateway.sendAndWait(createBookCommand);
    }

    @PutMapping("/{bookId}")
    public String updateBook(@RequestBody BookRequest bookRequest, @PathVariable String bookId){
        UpdateBookCommand updateBookCommand =
                new UpdateBookCommand(bookId, bookRequest.getName(), bookRequest.getAuthor(),bookRequest.isReady());
        return commandGateway.sendAndWait(updateBookCommand);
    }

    @DeleteMapping("/{bookId}")
    public String deleteBook(@PathVariable String bookId){
        DeleteCommand deleteBookCommand =
                new DeleteCommand(bookId);
        return commandGateway.sendAndWait(deleteBookCommand);
    }
}
