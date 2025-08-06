package uce.edu.we.api.service;

import java.util.List;

import uce.edu.we.api.repository.modelo.Estudiante;

public interface IEstudianteService {

    public void guardar(Estudiante estudiante);
    public void actualizar(Estudiante estudiante);
    public List<Estudiante> todosEstudiantes();
}
