package com.example.ProductService.dtos;
//
//import lombok.Getter;
//import lombok.Setter;
//@Getter
//@Setter
public class ExceptionDto {
    private String message;
    private String solution;

    public String getSolution() {
        return solution;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}