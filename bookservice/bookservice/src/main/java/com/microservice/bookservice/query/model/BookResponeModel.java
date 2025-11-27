package com.microservice.bookservice.query.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookResponeModel {
        private String id;
        private String name;
        private String author;
        private boolean isReady;
}
