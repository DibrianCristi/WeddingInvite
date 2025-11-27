package com.example.Invitatie.service;

import com.example.Invitatie.entity.Guest;
import com.example.Invitatie.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestService {

    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public Guest save(Guest guest) {
        if (guest.getChildrenCount() == null) {
            guest.setChildrenCount(0);
        }
        return guestRepository.save(guest);
    }

    public List<Guest> findAll() {
        return guestRepository.findAll();
    }

    public long getTotalChildren() {
        return guestRepository.getTotalChildren();
    }

    public long getTotalPeople() {
        return guestRepository.getTotalPeople();
    }
}
