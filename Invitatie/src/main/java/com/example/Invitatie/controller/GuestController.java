package com.example.Invitatie.controller;

import com.example.Invitatie.entity.Guest;
import com.example.Invitatie.service.GuestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GuestController {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    // Pagina principală cu invitația + formularul
    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("guest", new Guest());
        return "guest-form";
    }

    @PostMapping("/rsvp")
    public String submitRsvp(@ModelAttribute Guest guest, Model model) {
        guestService.save(guest);
        model.addAttribute("guest", guest);
        return "redirect:/?success";
    }
}
