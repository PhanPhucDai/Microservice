package com.microservice.EmployeeService.Command.Event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeUpdateEvent {

    private String id;
    private String firstName;

    private String lastName;

    private String Kin;

    private Boolean isDiscipline;
}
