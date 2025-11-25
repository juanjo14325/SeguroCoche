package org.iesvdm.segurocoche.Controller;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.iesvdm.segurocoche.Model.CotizacionSeguro;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/seguros")
public class SeguroCocheController {

    @GetMapping("/calculos/cotizacion/paso1")
    public String paso1 (Model model, @ModelAttribute CotizacionSeguro cotizacionSeguro, HttpSession httpSession){

        var cotizacionSeguroHttp = (CotizacionSeguro) httpSession.getAttribute("cotizacionSeguro");
        if (cotizacionSeguroHttp != null){

            model.addAttribute("cotizacionSeguro", cotizacionSeguroHttp);

        }else {

            model.addAttribute("cotizacionSeguro", new CotizacionSeguro());

        }

        return "paso1";

    }

    @GetMapping("/calculos/cotizacion/paso2")
    public String anteriorPaso3(Model model, HttpSession httpSession){

        var cotizacionSeguro = (CotizacionSeguro) httpSession.getAttribute("cotizacionSeguro");
        model.addAttribute("cotizacionSeguro", cotizacionSeguro);

        return "paso2";
    }

    @PostMapping("/calculos/cotizacion/paso2")
    public String paso1Submit (Model model, @ModelAttribute CotizacionSeguro cotizacionSeguro, HttpSession httpSession){

        httpSession.setAttribute("cotizacionSeguro", cotizacionSeguro);

        model.addAttribute("cotizacionSeguro", cotizacionSeguro);

        return "paso2";
    }

    @PostMapping("/calculos/cotizacion/paso3")
    public String paso2Submit (Model model, @ModelAttribute CotizacionSeguro cotizacionSeguro, HttpSession httpSession){

        var cotizacionSeguroHttp = (CotizacionSeguro) httpSession.getAttribute("cotizacionSeguro");

        if(cotizacionSeguro.getTipoCobertura() == null) {
            cotizacionSeguroHttp.setMarca(cotizacionSeguro.getMarca());
            cotizacionSeguroHttp.setModelo(cotizacionSeguro.getModelo());
            cotizacionSeguroHttp.setAnioMat(cotizacionSeguro.getAnioMat());
            cotizacionSeguroHttp.setUso(cotizacionSeguro.getUso());

        }
        model.addAttribute("cotizacionSeguro", cotizacionSeguroHttp);

        model.addAttribute("datosConductor", cotizacionSeguro.getNombre()
                + " | " + cotizacionSeguro.getEdad()
                + " | " + cotizacionSeguro.getAniosCarnet());
        model.addAttribute("datosVehiculo", cotizacionSeguro.getMarca()
                + " | " + cotizacionSeguro.getModelo()
                + " | " + cotizacionSeguro.getAnioMat()
                + " | " + cotizacionSeguro.getUso());

        if (cotizacionSeguro.getTipoCobertura() != null){

            cotizacionSeguroHttp.setTipoCobertura(cotizacionSeguro.getTipoCobertura());
            cotizacionSeguroHttp.setAsistencia(cotizacionSeguro.isAsistencia());
            cotizacionSeguroHttp.setVehSustitucion(cotizacionSeguro.isVehSustitucion());

            model.addAttribute("datosCobertura" , cotizacionSeguroHttp.getTipoCobertura()
                    + " | " + cotizacionSeguroHttp.isAsistencia()
                    + " | " + cotizacionSeguroHttp.isVehSustitucion());

        }


        return "paso3";
    }
}
