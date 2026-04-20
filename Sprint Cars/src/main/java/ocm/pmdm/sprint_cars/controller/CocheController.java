package ocm.pmdm.sprint_cars.controller;

import ocm.pmdm.sprint_cars.model.Coche;
import ocm.pmdm.sprint_cars.repository.CocheRepository;
import ocm.pmdm.sprint_cars.service.CocheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coches")
public class CocheController {

    @Autowired
    private CocheService cocheService;

    @GetMapping
    public List<Coche> getAllCoches(){
        return  cocheService.getAllCoches();
    }

    @GetMapping("/matricula/{matricula}")
    public Coche getCocheByMatricula(@PathVariable String matricula){
        return cocheService.getCocheByMatricula(matricula);
    }

    @GetMapping("/marca/{marca}")
    public List<Coche> getCocheByMarca( @PathVariable String marca){
        return cocheService.getCocheByMarca(marca);
    }
    @GetMapping("/baratos/{precio}")
    public List<Coche> getCochesByPrecio(@PathVariable double precio){
        return cocheService.getCochesByPrecio(precio);
    }

    @GetMapping("/buscarMarcaYAnio")
    public List<Coche> getCochesByMarcaAndAnio(@RequestParam String marca, @RequestParam Integer anio){
        return cocheService.getCochesByMarcaAndAnio(marca, anio);
    }

    @PostMapping
    public Coche saveCoche(@RequestBody Coche coche){
        return cocheService.saveCoche(coche);
    }

    @PutMapping("/{matricula}")
    public Coche updateCoche(@PathVariable String matricula, @RequestBody Coche coche){
        coche.setMatricula( matricula);
        return cocheService.updateCoche(matricula, coche);
    }

    @DeleteMapping("/{matricula}")
    public void deleteCoche(@PathVariable String matricula){
         cocheService.deleteCoche(matricula);
    }

    @DeleteMapping
    public void deleteAllCoches(){
        cocheService.deleteAllCoches();
    }
}
