package com.microservice.EmployeeService.Command.Agregate;

import com.microservice.EmployeeService.Command.Command.CreateEmployeeCommand;
import com.microservice.EmployeeService.Command.Command.DeleteEmployeeCommand;
import com.microservice.EmployeeService.Command.Command.UpdateEmployeeCommand;
import com.microservice.EmployeeService.Command.Event.EmployeeCreateEvent;
import com.microservice.EmployeeService.Command.Event.EmployeeDeleteEvent;
import com.microservice.EmployeeService.Command.Event.EmployeeUpdateEvent;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.springframework.beans.BeanUtils;

@NoArgsConstructor
@Aggregate
public class EmployeeAgregate {
    @AggregateIdentifier
    private String id;

    private String firstName;

    private String lastName;

    private String Kin;

    private Boolean isDiscipline;

    @CommandHandler
    public EmployeeAgregate(CreateEmployeeCommand model) {
        EmployeeCreateEvent employeeCreateEvent = new EmployeeCreateEvent();
        BeanUtils.copyProperties(model, employeeCreateEvent);
        AggregateLifecycle.apply(employeeCreateEvent);
    }

    @CommandHandler
    public void handle(UpdateEmployeeCommand model) {
        EmployeeUpdateEvent employeeUpdateEvent = new EmployeeUpdateEvent();
        BeanUtils.copyProperties(model, employeeUpdateEvent);
        AggregateLifecycle.apply(employeeUpdateEvent);
    }

    @CommandHandler
    public void handle(DeleteEmployeeCommand model) {
        EmployeeDeleteEvent employeeUpdateEvent = new EmployeeDeleteEvent();
        BeanUtils.copyProperties(model, employeeUpdateEvent);
        AggregateLifecycle.apply(employeeUpdateEvent);
    }



    @EventSourcingHandler
    public void on (EmployeeUpdateEvent model) {
        this.id = model.getId();
        this.Kin = model.getKin();
        this.lastName = model.getLastName();
        this.firstName = model.getFirstName();
        this.isDiscipline = model.getIsDiscipline();
    }

    @EventSourcingHandler
    public void on (EmployeeCreateEvent model) {
        this.id = model.getId();
        this.Kin = model.getKin();
        this.lastName = model.getLastName();
        this.firstName = model.getFirstName();
        this.isDiscipline = model.getIsDiscipline();
    }

    @EventSourcingHandler
    public void on (EmployeeDeleteEvent model) {
        this.id = model.getId();
    }
}
