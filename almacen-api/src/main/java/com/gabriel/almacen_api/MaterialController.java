package com.gabriel.almacen_api; // <- ¡Aquí estaba el detalle clave!

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/materiales") // Define la ruta base para todos los métodos
public class MaterialController {

    @Autowired
    private MaterialRepository materialRepository;

    // 1. C (Create): Guardar un nuevo material
    @PostMapping
    public Material guardarMaterial(@Valid @RequestBody Material material) {
        return materialRepository.save(material);
    }

    // 2. R (Read): Obtener todos los materiales
    @GetMapping
    public List<Material> obtenerTodos() {
        return materialRepository.findAll();
    }

    @GetMapping("/buscar")
    public List<Material> buscarMateriales(@RequestParam String nombre){
        return  materialRepository.findByNombreContainingIgnoreCase(nombre);
    }

    // 3. U (Update): Actualizar un material existente
    @PutMapping("/{id}")
    public Material actualizarMaterial(@Valid @PathVariable Long id, @RequestBody Material materialDetalles) {
        Material material = materialRepository.findById(id).orElseThrow();
        material.setNombre(materialDetalles.getNombre());
        material.setDescripcion(materialDetalles.getDescripcion());
        material.setPrecio(materialDetalles.getPrecio());
        material.setStock(materialDetalles.getStock());
        return materialRepository.save(material);
    }

    // 4. D (Delete): Borrar un material
    @DeleteMapping("/{id}")
    public String borrarMaterial(@PathVariable Long id) {
        materialRepository.deleteById(id);
        return "Material eliminado correctamente";
    }
}