package com.empresa.empresa.restcontroller;

import com.empresa.empresa.model.Empleado;
import com.empresa.empresa.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empleados")
@CrossOrigin(origins = "http://localhost:4200/")
public class EmpleadoRestController {

    @Autowired
    private EmpleadoService empleadoService;


    @PostMapping()
    public ResponseEntity<Void> createEmpleado(@RequestBody Empleado empleado) {
        this.empleadoService.createEmpleado(empleado);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> getAllEmpleados() {
        List<Empleado> empleados = this.empleadoService.getAllEmpleados();

        if (empleados.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(empleados);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> getEmpleadoById(@PathVariable int id) {
        Empleado empleado = this.empleadoService.getEmpleadoById(id);
        return ResponseEntity.ok(empleado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateEmpleado(@PathVariable int id, @RequestBody Empleado empleado) {
        this.empleadoService.updateEmpleado(id, empleado);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmpleado(@PathVariable int id) {
        this.empleadoService.deleteEmpleado(id);
        return ResponseEntity.noContent().build();
    }
}
