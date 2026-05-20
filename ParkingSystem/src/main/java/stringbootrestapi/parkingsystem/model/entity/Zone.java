package stringbootrestapi.parkingsystem.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "zones")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class Zone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "zone_id")
    private int id;

    @Column(name = "zone_name", length = 100, nullable = false)
    private String name;

    @Column(name = "zone_capacity", nullable = false)
    private int capacity;

    @Column(name = "zone_occupiedSpots", nullable = false)
    private int occupiedSpots;

    @OneToMany(mappedBy = "zone")
    private List<ParkingTicket> parkingTickets;
}
