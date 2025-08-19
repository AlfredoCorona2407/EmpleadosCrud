package com.empresa.empresa.repository;

import com.empresa.empresa.model.Empleado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmpleadoRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public void createEmpleado(Empleado empleado) {
        String sql = "INSERT INTO empleado (nombre, email, puesto, salario) VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(sql, empleado.getNombre(), empleado.getEmail(), empleado.getPuesto(), empleado.getSalario());
    }

    public int checkEmail(String email) {
        String sql = "SELECT COUNT(*) FROM empleado WHERE email = ?";

        return jdbcTemplate.queryForObject(sql, Integer.class, email);
    }

    public List<Empleado> findAllEmpleados() {
        String sql = "SELECT id, nombre, email, puesto, salario FROM empleado";

        List<Empleado> empleados = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Empleado empleado = new Empleado();
            empleado.setId(rs.getInt("id"));
            empleado.setNombre(rs.getString("nombre"));
            empleado.setEmail(rs.getString("email"));
            empleado.setPuesto(rs.getString("puesto"));
            empleado.setSalario(rs.getDouble("salario"));
            return empleado;
        });

        return empleados;
    }

    public Empleado getEmpleadoById(int id) {
        String sql = "SELECT id, nombre, email, puesto, salario FROM empleado WHERE id = ?";

        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                Empleado empleado = new Empleado();
                empleado.setId(rs.getInt("id"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setEmail(rs.getString("email"));
                empleado.setPuesto(rs.getString("puesto"));
                empleado.setSalario(rs.getDouble("salario"));
                return empleado;
            }, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public int updateEmpleado(int id, Empleado empleado) {
        String sql = "UPDATE empleado SET nombre = ?, email = ?, puesto = ?, salario = ? WHERE id = ?";

        return jdbcTemplate.update(sql, empleado.getNombre(), empleado.getEmail(), empleado.getPuesto(), empleado.getSalario(), id);
    }

    public int deleteEmpleado(int id) {
        String sql = "DELETE FROM empleado WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }
}
