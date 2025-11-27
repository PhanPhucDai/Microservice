package com.microservice.EmployeeService.Command.Event;

import com.microservice.EmployeeService.Command.Data.Employee;
import com.microservice.EmployeeService.Command.Data.EmployeeReponsitory;
import jakarta.ws.rs.NotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.DisallowReplay;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
@AllArgsConstructor
public class EmployeeEvent {
    private EmployeeReponsitory employeeReponsitory;

    @EventHandler
    public void on(EmployeeCreateEvent event){
        Employee employee = new Employee();
        BeanUtils.copyProperties(event, employee);
        employeeReponsitory.save(employee);
    }

    @EventHandler
    public void on(EmployeeUpdateEvent event){
        Optional<Employee> employee = employeeReponsitory.findById(event.getId());
        employee.orElseThrow(()->new NotFoundException("Employee not found: "+event.getId()));
        employee.ifPresent(employeeOld -> {
            employeeOld.setLastName(event.getLastName());
            employeeOld.setFirstName(event.getFirstName());
            employeeOld.setKin(event.getKin());
            employeeOld.setIsDiscipline(event.getIsDiscipline());
        });
        employeeReponsitory.save(employee.get());
    }

    @EventHandler
    @DisallowReplay
    public void on(EmployeeDeleteEvent  event){
        try {
            Optional<Employee> employee = employeeReponsitory.findById(event.getId());
            employee.orElseThrow(()->new NotFoundException("Employee not found: "+event.getId()));
            employeeReponsitory.delete(employee.get());
        } catch (Exception e) {
            log.error(e.getMessage());
        }

    }
}
