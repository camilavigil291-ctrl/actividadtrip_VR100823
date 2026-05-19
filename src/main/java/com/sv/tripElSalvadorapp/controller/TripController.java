package com.sv.tripElSalvadorapp.controller;

import java.beans.PropertyEditorSupport;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sv.tripElSalvadorapp.model.Categoria;
import com.sv.tripElSalvadorapp.model.Trip;
import com.sv.tripElSalvadorapp.service.ICategoriaService;
import com.sv.tripElSalvadorapp.service.ITripService;

@Controller
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private ITripService serviceTrip;

    @Autowired
    private ICategoriaService serviceCategoria;

    @InitBinder
    public void initBinder(WebDataBinder webDataBinder) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        webDataBinder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, false));

        webDataBinder.registerCustomEditor(Categoria.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) throws IllegalArgumentException {
                if (text == null || text.isEmpty()) {
                    setValue(null);
                    return;
                }

                Integer idCategoria = Integer.parseInt(text);

                for (Categoria cat : serviceCategoria.buscarTodas()) {
                    if (cat.getId().equals(idCategoria)) {
                        setValue(cat);
                        return;
                    }
                }

                setValue(null);
            }
        });
    }

    @GetMapping("/home")
    public String mostrarHome(Model model) {
        model.addAttribute("trips", serviceTrip.buscarTodos());
        return "home";
    }

    @GetMapping("/tabla")
    public String mostrarTabla(Model model) {
        model.addAttribute("trips", serviceTrip.buscarTodos());
        return "trips/tabla";
    }

    @GetMapping("/view/{id}")
    public String verDetalle(@PathVariable("id") int idTrip, Model model) {
        Trip trip = serviceTrip.buscarPorId(idTrip);
        model.addAttribute("trip", trip);
        return "trips/detalle";
    }

    @GetMapping("/delete")
    public String eliminar(@RequestParam("id") int idTrip, RedirectAttributes attributes) {
        serviceTrip.eliminar(idTrip);
        attributes.addFlashAttribute("msg", "Trip eliminado correctamente");
        return "redirect:/trips/tabla";
    }

    @GetMapping("/create")
    public String crear(Model model) {
        Trip trip = new Trip();
        model.addAttribute("trip", trip);
        model.addAttribute("categorias", serviceCategoria.buscarTodas());
        return "trips/formTrip";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute("trip") Trip trip,
                          BindingResult result,
                          @RequestParam("archivoImagen") MultipartFile archivo,
                          RedirectAttributes attributes,
                          Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categorias", serviceCategoria.buscarTodas());
            return "trips/formTrip";
        }

        if (!archivo.isEmpty()) {
            String nombreArchivo = System.currentTimeMillis() + "_"
                    + archivo.getOriginalFilename()
                    .replace(" ", "_")
                    .replace("(", "")
                    .replace(")", "");

            String ruta = System.getProperty("user.dir") + "/src/main/resources/static/images/";

            try {
                File directorio = new File(ruta);
                if (!directorio.exists()) {
                    directorio.mkdirs();
                }

                File destino = new File(ruta + nombreArchivo);
                archivo.transferTo(destino);
                trip.setImagen(nombreArchivo);

                System.out.println("Imagen guardada en: " + destino.getAbsolutePath());

            } catch (IOException e) {
                System.out.println("Error al guardar imagen: " + e.getMessage());
                e.printStackTrace();
            }
        }

        serviceTrip.guardar(trip);
        attributes.addFlashAttribute("msg", "Trip guardado correctamente");

        return "redirect:/trips/tabla";
    }
}