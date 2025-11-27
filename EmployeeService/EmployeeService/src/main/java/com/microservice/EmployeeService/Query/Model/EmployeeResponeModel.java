package com.microservice.EmployeeService.Query.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponeModel {

    private String id;

    private String firstName;

    private String lastName;

    private String Kin;

    private Boolean isDiscipline;
}
