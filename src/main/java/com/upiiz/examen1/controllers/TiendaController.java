package com.upiiz.examen1.controllers;

import com.upiiz.examen1.models.Tienda;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tiendas")
public class TiendaController {

    private List<Tienda> tiendas = new ArrayList<>();

    public TiendaController() {
        tiendas.add(new Tienda(1, "Tienda Centro", "Av. Hidalgo 101", "4921112233", "Zacatecas"));
        tiendas.add(new Tienda(2, "Sucursal Norte", "Blvd. Héroes 202", "4922223344", "Guadalupe"));
        tiendas.add(new Tienda(3, "Mini Súper Sol", "Calle Juárez 303", "4923334455", "Fresnillo"));
        tiendas.add(new Tienda(4, "Abarrotes Luna", "Calle Madero 404", "4924445566", "Zacatecas"));
        tiendas.add(new Tienda(5, "Tienda La Estrella", "Av. Revolución 505", "4925556677", "Guadalupe"));
        tiendas.add(new Tienda(6, "Súper Express", "Calle 5 de Mayo 606", "4926667788", "Zacatecas"));
        tiendas.add(new Tienda(7, "Tienda El Parque", "Av. Universidad 707", "4927778899", "Zacatecas"));
        tiendas.add(new Tienda(8, "Sucursal Sur", "Vialidad Arroyo 808", "4928889900", "Guadalupe"));
        tiendas.add(new Tienda(9, "Mini Súper 24/7", "Calle Aldama 909", "4929990011", "Fresnillo"));
        tiendas.add(new Tienda(10, "Abarrotes El Águila", "Av. Morelos 100", "4921011122", "Jerez"));
    }

    @GetMapping
    public String listarTiendas(Model model) {
        model.addAttribute("tiendas", tiendas);
        return "lista"; 
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioCrear(Model model) {
        model.addAttribute("tienda", new Tienda());
        return "crear"; 
    }

    @PostMapping("/nuevo")
    public String guardarTienda(@ModelAttribute Tienda tienda) {
        tiendas.add(tienda);
        return "redirect:/tiendas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Integer id, Model model) {
        Tienda tiendaEncontrada = tiendas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("tienda", tiendaEncontrada);
        return "editar"; 
    }

    @PostMapping("/editar/{id}")
    public String actualizarTienda(@PathVariable("id") Integer id, @ModelAttribute Tienda tienda) {
        for (int i = 0; i < tiendas.size(); i++) {
            if (tiendas.get(i).getId().equals(id)) {
                tiendas.set(i, tienda);
                break;
            }
        }
        return "redirect:/tiendas";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarFormularioEliminar(@PathVariable("id") Integer id, Model model) {
        Tienda tiendaEncontrada = tiendas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("tienda", tiendaEncontrada);
        return "eliminar"; 
    }

    @PostMapping("/eliminar/{id}")
    public String borrarTienda(@PathVariable("id") Integer id) {
        tiendas.removeIf(t -> t.getId().equals(id));
        return "redirect:/tiendas";
    }
}