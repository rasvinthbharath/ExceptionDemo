package com.exceptiondemo.Exceptiondemo.exception;

public class StudentNotFoundException extends RuntimeException{
  public StudentNotFoundException (String message){
      super(message);
  }
}
