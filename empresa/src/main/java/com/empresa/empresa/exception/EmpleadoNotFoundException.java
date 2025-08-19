package com.empresa.empresa.exception;

public class EmpleadoNotFoundException extends RuntimeException {
  public EmpleadoNotFoundException(int id) {
    super("Empleado con id - " + id + " no encontrado.");
  }
}
