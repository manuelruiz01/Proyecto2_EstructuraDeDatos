package proyecto2.proyecto2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import proyecto2.proyecto2.entity.Palabra;
import proyecto2.proyecto2.model.CreatePalabraRequest;
import proyecto2.proyecto2.service.BenchMarkService;
import proyecto2.proyecto2.service.DictionaryService;

import java.util.Dictionary;
import java.util.List;

@RestController
//@RequestMapping("/palabra")

public class DictionaryController {
    @Autowired
    private DictionaryService dictionaryService;
    @Autowired
    private BenchMarkService benchMarkService;

    //Insertar
    @PostMapping("/palabra")
    public Palabra crear (@RequestBody CreatePalabraRequest palabra){
        return dictionaryService.crear(palabra);
    }

    //Actualizar
    @PutMapping("/palabra")
    public void actualizar (@RequestBody Palabra palabra){
        dictionaryService.actualizar(palabra);
    }

    //Eliminar
    @DeleteMapping("/palabra/{palabra}")
    public String eliminar (@PathVariable String palabra){
        return dictionaryService.eliminarPalabra(palabra);
    }


    //Buscar por ID
    @GetMapping("/buscar/id/{id}")
    public Palabra buscarPorId (@PathVariable int id){
        return dictionaryService.buscarPorid(id);
    }

    //Bucar por palabra exacta
    @GetMapping("/buscar/palabra/{palabra}")
    public Palabra buscarPorPalabra (@PathVariable String palabra){
        return dictionaryService.buscarPorPalabra(palabra);
    }

    //Buscar por prefijo
    @GetMapping("/prefijo/{prefix}")
    public List<Palabra> buscarPorPrefijo (@PathVariable String prefix, @RequestParam int limite, @RequestParam String orden, @RequestParam String ordenarPor){
        return dictionaryService.buscarPorPrefijo(prefix,limite,ordenarPor,orden);

    }

    //Buscar con comodines
    @GetMapping("/comodin/{patron}")
    public List<Palabra> buscarPorComodin(@PathVariable String patron, @RequestParam int limite, @RequestParam String orden, @RequestParam String ordenarPor){
        return dictionaryService.buscarPorComodin(patron, limite,ordenarPor,orden);
    }

    //Top k mas frecuentes
    @GetMapping("/masFrecuentes/{k}")
    public Palabra[] topKMasFrecuentes(@PathVariable int k){
        return dictionaryService.topKMasFrecuentes(k);

    }

    //Top k alfabeticamente
    @GetMapping("/menorValorAlfabetico/{k}")
    public Palabra[] topKMenorValorAlfabetico(@PathVariable int k){
        return dictionaryService.topKAlfabeticamente(k);
    }

    //Importar
    @GetMapping("/importar")
    public String importar(){
        dictionaryService.importar("diccionario.csv");
        return "Estado anterior del diccionario importado con exito";
    }

    //Simular
    @GetMapping("/benchmark")
    public String benchmark(){
        return benchMarkService.Simulacion();
    }



}
