package com.btvn.ex2.model;

import jakarta.validation.constraints.NotNull;

public class EmployeeDto {
    @NotNull(message = "Chưa điền tuổi! ")
    private Integer age;

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
