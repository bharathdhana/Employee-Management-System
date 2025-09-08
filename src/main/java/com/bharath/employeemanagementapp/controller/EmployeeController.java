package com.bharath.employeemanagementapp.controller;

import com.bharath.employeemanagementapp.model.Employee;
import com.bharath.employeemanagementapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    //DISPLAY LIST OF EMPLOYEES
    @GetMapping("/")
    public String getAllEmployees(Model model) {
        return findPaginated(1, "firstName", "asc",model);
//        model.addAttribute("employees", employeeService.getAllEmployees());
//        return "index";
    }


    //Create Model Attribute to Bind Form Data
    @GetMapping("/showForm")
    public String AddNewEmployee(Model model) {
        Employee employee = new Employee();
        model.addAttribute("employees", employee);
        return "addemployee";
    }


    //Save Employee to Database
    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute("employees") Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/";
    }

    //Update Employee by Getting Id
    @GetMapping("/updateForm/{id}")
    public String  updateEmployee(@PathVariable("id") Long id, Model model) {
        //Get Employee from service
        Employee employee = employeeService.getEmployeeById(id);

        //set object as model attr to pre-populate form
        model.addAttribute("employees", employee);
        return "updateemployee";
        }
    @GetMapping("/Delete/{id}")
    public String deleteEmployee(@PathVariable("id") Long id, Model model) {
        //Call Delete Method
        this.employeeService.deleteEmployeeById(id);
        return "redirect:/";
    }

    //

    @GetMapping("/page/{pageNo}")
    public String findPaginated(@PathVariable("pageNo") int pageNo,
                                @RequestParam("sortField") String sortField,
                                @RequestParam("sortDirection")  String sortDirection,
                                Model model) {
        int pageSize = 5;
        Page<Employee> page = employeeService.findPaginated(pageNo, pageSize, sortField, sortDirection);
        List<Employee> listemployees = page.getContent();

        model.addAttribute("currentpage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());

        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDirection", sortDirection);
        model.addAttribute("reverseSortDirection", sortDirection.equals("asc") ? "desc" : "asc");

        model.addAttribute("items", listemployees);
        model.addAttribute("employees", listemployees);
        return "index";
    }
}

