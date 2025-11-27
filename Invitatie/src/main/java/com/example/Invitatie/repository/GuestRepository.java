package com.example.Invitatie.repository;

import com.example.Invitatie.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    // Total copii DOAR pentru cei care vin (SINGUR sau DOI_ADULTI)
    @Query("""
           SELECT COALESCE(SUM(
               CASE 
                   WHEN g.attendanceStatus = 'SINGUR' 
                        OR g.attendanceStatus = 'DOI_ADULTI'
                   THEN COALESCE(g.childrenCount, 0)
                   ELSE 0
               END
           ), 0)
           FROM Guest g
           """)
    long getTotalChildren();

    // Total persoane (adulți + copii) DOAR pentru cei care vin
    @Query("""
           SELECT COALESCE(SUM(
               CASE
                   WHEN g.attendanceStatus = 'NU_VIN' THEN 0
                   WHEN g.attendanceStatus = 'SINGUR' 
                       THEN 1 + COALESCE(g.childrenCount, 0)
                   WHEN g.attendanceStatus = 'DOI_ADULTI' 
                       THEN 2 + COALESCE(g.childrenCount, 0)
                   ELSE 0
               END
           ), 0)
           FROM Guest g
           """)
    long getTotalPeople();
}
