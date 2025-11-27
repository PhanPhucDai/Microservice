package com.microservice.bookservice.query.controller;

import com.Microservice.CommonService.Service.KafkaService;
import com.microservice.bookservice.query.model.BookResponeModel;
import com.microservice.bookservice.query.queries.GetAllBookQueries;
import com.microservice.bookservice.query.queries.GetBookDeitailQuery;
import lombok.AllArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@AllArgsConstructor
public class BookQueryController {
    private QueryGateway queryGateway;
    private KafkaService kafkaService;

    @GetMapping("")
    public List<BookResponeModel> bookResponeModelList(){
        GetAllBookQueries query = new GetAllBookQueries();
         return queryGateway.query(query, ResponseTypes.multipleInstancesOf(BookResponeModel.class)).join();
    }

    @GetMapping("{bookId}")
    public BookResponeModel bookDeitalRespone(@PathVariable String bookId){
        GetBookDeitailQuery query = new GetBookDeitailQuery(bookId);
        return queryGateway.query(query, ResponseTypes.instanceOf(BookResponeModel.class)).join();
    }

    @PostMapping("/sendMessage")
    public void sendMessage(@RequestBody String mesage){
        kafkaService.sendMessage("test",mesage);
    }
}
