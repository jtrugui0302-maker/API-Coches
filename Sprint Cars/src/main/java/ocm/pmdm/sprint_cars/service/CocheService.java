package ocm.pmdm.sprint_cars.service;

import ocm.pmdm.sprint_cars.model.Coche;
import ocm.pmdm.sprint_cars.repository.CocheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CocheService {

    @Autowired
    private CocheRepository cocheRepository;

    public List<Coche> getAllCoches(){
        return  cocheRepository.findAll();
    }

    public Coche getCocheByMatricula( String matricula){
        return cocheRepository.getReferenceById(matricula);
    }

    public List<Coche> getCocheByMarca(  String marca){
        return cocheRepository.findByMarca(marca);
    }
    public List<Coche> getCochesByPrecio( double precio){
        return cocheRepository.findByPrecioLessThan(precio);
    }

    public List<Coche> getCochesByMarcaAndAnio( String marca,  Integer anio){
        return cocheRepository.findByMarcaAndAnio(marca, anio);
    }

    public Coche saveCoche(Coche coche){

        if (!coche.getMatricula().matches("^[0-9]{4}[BCDFGHJKLMNPQRSTVWXYZ]{3}$")){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La matrícula introducida no es valida");
        } else if (coche.getAnio() < 2010) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El año introducido no es válido");
        }else if(coche.getPrecio() < 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El precio introducido no es válido");
        }
        return cocheRepository.save(coche);
    }

    public Coche updateCoche(String matricula, Coche coche){
        coche.setMatricula(matricula);
        return cocheRepository.save(coche);
    }

    public void deleteCoche( String matricula){
         cocheRepository.deleteById(matricula);
    }

    public void deleteAllCoches(){
         cocheRepository.deleteAll();
    }

}
