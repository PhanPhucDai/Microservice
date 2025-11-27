package com.microservice.bookservice.query.projection;

import com.microservice.bookservice.command.data.Book;
import com.microservice.bookservice.command.data.BookRepository;
import com.microservice.bookservice.query.model.BookResponeModel;
import com.microservice.bookservice.query.queries.GetAllBookQueries;
import com.microservice.bookservice.query.queries.GetBookDeitailQuery;
import lombok.AllArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class BookProjection {
    private BookRepository bookRepository;

    @QueryHandler
    public List<BookResponeModel> handle(GetAllBookQueries query) {
        List<Book> list = bookRepository.findAll();
        List<BookResponeModel> modelList = new ArrayList<>();

        list.forEach(book -> {
            BookResponeModel model = new BookResponeModel();
            BeanUtils.copyProperties(book, model);
            modelList.add(model);
        });
        return modelList;
    }

    @QueryHandler
    public BookResponeModel handle(GetBookDeitailQuery query) throws Exception {
        BookResponeModel bookResponeModel = new BookResponeModel();
        Book book = bookRepository.findById(query.getId()).orElseThrow(()-> new Exception("Ma sach khong duoc tim thay: " + query.getId()));
        BeanUtils.copyProperties(book, bookResponeModel);

        return bookResponeModel;
    }
}
