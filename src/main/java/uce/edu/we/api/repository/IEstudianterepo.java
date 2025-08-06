package uce.edu.we.api.repository;

import java.util.List;

import uce.edu.we.api.repository.modelo.Estudiante;

public interface IEstudianterepo {


    public void insertar(Estudiante estudiante);
    public void actualizar(Estudiante estudiante);
    public List<Estudiante> todosEstudiantes();
}
