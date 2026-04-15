package com.btvn.ex2.controller;

import com.btvn.ex2.model.EmployeeDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class EmployeeController {
    @GetMapping("/hr/add-employee")
    public String showAddEmployeePage(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "form";
    }

    @PostMapping("/hr/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("employee", employee);
            return "employee-form";
        }

        model.addAttribute("employee", employee);
        return "redirect:/hr/success";
    }


}
