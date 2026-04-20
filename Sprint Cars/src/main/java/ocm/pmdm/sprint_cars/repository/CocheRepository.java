package ocm.pmdm.sprint_cars.repository;

import ocm.pmdm.sprint_cars.model.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CocheRepository extends JpaRepository<Coche,String> {

    List<Coche> findByMarca(String marca);
    List<Coche> findByPrecioLessThan(double precio);
    List<Coche> findByMarcaAndAnio(String marca, Integer anio);

}
