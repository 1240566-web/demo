package com.example.demo.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.demo.model.Alumno;

@Service
public class AlumnoService {
    private final List<Alumno> alumnos = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGen = new AtomicLong(1);

    public List<Alumno> findAll() {
        return new ArrayList<>(alumnos);
    }

    public void add(String nombre, String apellido, double calificacion) {
        alumnos.add(new Alumno(idGen.getAndIncrement(), nombre, apellido, calificacion));
    }

    public void remove(long id) {
        alumnos.removeIf(a -> a.getId() == id);
    }

    public double promedio() {
        return alumnos.stream().mapToDouble(Alumno::getCalificacion).average().orElse(0.0);
    }
}
