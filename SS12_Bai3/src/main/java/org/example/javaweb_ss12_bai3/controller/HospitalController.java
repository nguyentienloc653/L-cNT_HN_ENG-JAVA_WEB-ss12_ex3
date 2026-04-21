package org.example.javaweb_ss12_bai3.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HospitalController {

    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;

    @GetMapping()
    public String getHospitalInfo(Model model) {
        model.addAttribute("name", name);
        model.addAttribute("hotline", hotline);
        return "hospital"; // trả về hospital.html
    }
}
