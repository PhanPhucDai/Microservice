package com.microservice.EmployeeService.Query.Projections;

import com.microservice.EmployeeService.Command.Data.Employee;
import com.microservice.EmployeeService.Command.Data.EmployeeReponsitory;
import com.microservice.EmployeeService.Query.Model.EmployeeResponeModel;
import com.microservice.EmployeeService.Query.Queries.GetAllEmployee;
import com.microservice.EmployeeService.Query.Queries.GetDetailEmployee;
import lombok.AllArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class EmployeeProjections {
    private EmployeeReponsitory employeeReponsitory;

    @QueryHandler
    public List<EmployeeResponeModel> employeeResponeModels(GetAllEmployee getAllEmployee) {
        List<Employee> list = employeeReponsitory.findAllByIsDiscipline(getAllEmployee.getIsDisciplined());
        return list.stream().map(employee -> {
            EmployeeResponeModel model = new EmployeeResponeModel();
            BeanUtils.copyProperties(employee, model);
            return model;
        }).toList();
    }

    @QueryHandler
    public EmployeeResponeModel employeeResponeModel(GetDetailEmployee getDetailEmployee) throws Exception {
        Employee employee = employeeReponsitory.findById(getDetailEmployee.getId()).orElseThrow(() ->
                new Exception("Employee not found")
        );
        EmployeeResponeModel employeeResponeModel = new EmployeeResponeModel();
        BeanUtils.copyProperties(employee, employeeResponeModel);
        return employeeResponeModel;
    }
}
