package com.microservice.EmployeeService.Query.Contronller;

import com.microservice.EmployeeService.Query.Model.EmployeeResponeModel;
import com.microservice.EmployeeService.Query.Queries.GetAllEmployee;
import com.microservice.EmployeeService.Query.Queries.GetDetailEmployee;
import lombok.AllArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@AllArgsConstructor
public class EmployeeController {

    private QueryGateway queryGateway;

    @GetMapping()
    public List<EmployeeResponeModel> modelList(@RequestParam(required = false, defaultValue = "false") Boolean isDiscipline) {
        return queryGateway.query(new GetAllEmployee(isDiscipline), ResponseTypes.multipleInstancesOf(EmployeeResponeModel.class)).join();
    }

    @GetMapping("{employeeID}")
    public EmployeeResponeModel getDetailEmployee(@PathVariable String employeeID) {
        return queryGateway.query(new GetDetailEmployee(employeeID), ResponseTypes.instanceOf(EmployeeResponeModel.class)).join();
    }

}

