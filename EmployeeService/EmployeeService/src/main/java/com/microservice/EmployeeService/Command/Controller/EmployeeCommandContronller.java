package com.microservice.EmployeeService.Command.Controller;


import com.microservice.EmployeeService.Command.Command.CreateEmployeeCommand;
import com.microservice.EmployeeService.Command.Command.DeleteEmployeeCommand;
import com.microservice.EmployeeService.Command.Command.UpdateEmployeeCommand;
import com.microservice.EmployeeService.Command.Model.EmployeeCreateModel;
import com.microservice.EmployeeService.Command.Model.EmployeeUpdateModel;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class EmployeeCommandContronller {
    private CommandGateway commandGateway;

    @PostMapping("")
    public String addEmployee(@Valid @RequestBody EmployeeCreateModel model) {
        CreateEmployeeCommand createEmployeeCommand =
                new CreateEmployeeCommand(UUID.randomUUID().toString(), model.getFirstName(), model.getLastName(),model.getKin(), false);
        return commandGateway.sendAndWait(createEmployeeCommand);
    }

    @PutMapping("/{employeeId}")
    public String updateEmployee(@Valid @RequestBody EmployeeUpdateModel model,@PathVariable String employeeId) {
        UpdateEmployeeCommand createEmployeeCommand =
                new UpdateEmployeeCommand(employeeId, model.getFirstName(), model.getLastName(),model.getKin(), model.getIsDiscipline());
        return commandGateway.sendAndWait(createEmployeeCommand);
    }

    @DeleteMapping("/{employeeId}")
    public String deleteEmployee(  @PathVariable String employeeId) {
        DeleteEmployeeCommand createEmployeeCommand =
                new DeleteEmployeeCommand(employeeId);
        return commandGateway.sendAndWait(createEmployeeCommand);
    }
}
