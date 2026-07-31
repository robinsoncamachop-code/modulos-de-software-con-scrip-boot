package com.sena.moralespicture.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sena.moralespicture.model.Cliente;
import com.sena.moralespicture.repository.ClienteRepository;

import jakarta.validation.Valid;

// Controlador encargado de mostrar el formulario y guardar clientes en la base de datos.
@Controller
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Carga la pagina principal con el formulario y la lista de clientes guardados.
    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        if (!model.containsAttribute("cliente")) {
            model.addAttribute("cliente", new Cliente());
        }
        model.addAttribute("clientes", clienteRepository.findAll());
        return "index";
    }

    // Recibe los datos del formulario, valida los campos y guarda el cliente si todo es correcto.
    @PostMapping("/clientes/guardar")
    public String guardarCliente(
            @Valid @ModelAttribute("cliente") Cliente cliente,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("clientes", clienteRepository.findAll());
            return "index";
        }

        clienteRepository.save(cliente);
        redirectAttributes.addFlashAttribute("mensaje", "Cliente guardado correctamente.");
        return "redirect:/";
    }
}
