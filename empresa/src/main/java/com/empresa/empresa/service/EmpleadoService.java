package com.empresa.empresa.service;

import com.empresa.empresa.exception.EmpleadoNotFoundException;
import com.empresa.empresa.model.Empleado;
import com.empresa.empresa.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;


    @Transactional
    public void createEmpleado(Empleado empleado) {
        int dupEmail = this.empleadoRepository.checkEmail(empleado.getEmail());

        if (dupEmail > 0) {
            throw new IllegalArgumentException("Ya existe un empleado registrado con el email introducido.");
        }

        this.empleadoRepository.createEmpleado(empleado);
    }

    public List<Empleado> getAllEmpleados() {

        return this.empleadoRepository.findAllEmpleados();
    }

    public Empleado getEmpleadoById(int id) {
        Empleado empleado = this.empleadoRepository.getEmpleadoById(id);

        if (empleado == null) {
            throw new EmpleadoNotFoundException(id);
        }

        return empleado;
    }

    @Transactional
    public void updateEmpleado(int id, Empleado empleado) {
        int affectedRows = this.empleadoRepository.updateEmpleado(id, empleado);

        if (affectedRows == 0) {
            throw new EmpleadoNotFoundException(id);
        }
    }

    @Transactional
    public void deleteEmpleado(int id) {
        int deletedRows = this.empleadoRepository.deleteEmpleado(id);

        if (deletedRows == 0) {
            throw new EmpleadoNotFoundException(id);
        }
    }
}
