package com.example.Invitatie.controller;

import com.example.Invitatie.entity.Guest;
import com.example.Invitatie.repository.GuestRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class AdminController {

    private final GuestRepository guestRepository;

    public AdminController(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    @GetMapping("/admin")
    public String listGuests(Model model) {
        // sortare direct din DB: după lastName, apoi firstName, case-insensitive
        List<Guest> guests = guestRepository.findAll(
                Sort.by(
                        Sort.Order.by("lastName").ignoreCase(),
                        Sort.Order.by("firstName").ignoreCase()
                )
        );

        model.addAttribute("guests", guests);

        // folosim metodele din repository
        long totalChildren = guestRepository.getTotalChildren();
        long totalPeople = guestRepository.getTotalPeople();

        model.addAttribute("totalChildren", totalChildren);
        model.addAttribute("totalPeople", totalPeople);

        return "admin-dashboard"; // numele șablonului HTML
    }

    @PostMapping("/guests/{id}/delete")
    public String deleteGuest(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        guestRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Invitatul a fost șters.");
        return "redirect:/admin/guests";
    }
}