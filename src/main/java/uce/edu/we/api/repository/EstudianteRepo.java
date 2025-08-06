package uce.edu.we.api.repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import uce.edu.we.api.repository.modelo.Estudiante;

@Transactional
@ApplicationScoped
public class EstudianteRepo implements IEstudianterepo {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void insertar(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

    @Override
    public List<Estudiante> todosEstudiantes() {
        return this.entityManager.createQuery("SELECT e FROM Estudiante e",Estudiante.class).getResultList();
    }

}
