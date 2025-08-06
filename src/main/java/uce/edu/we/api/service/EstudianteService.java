package uce.edu.we.api.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.we.api.repository.IEstudianterepo;
import uce.edu.we.api.repository.modelo.Estudiante;

@ApplicationScoped
public class EstudianteService implements  IEstudianteService{

    @Inject
    private IEstudianterepo estudianterepo;

    @Override
    public void guardar(Estudiante estudiante) {
        this.estudianterepo.insertar(estudiante);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.estudianterepo.actualizar(estudiante);
    }

    @Override
    public List<Estudiante> todosEstudiantes() {
        return this.estudianterepo.todosEstudiantes();
    }

}
