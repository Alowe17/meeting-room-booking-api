package com.company.booking.service;

import com.company.booking.model.dto.room.CreateRoomRq;
import com.company.booking.model.dto.room.FullRoomRs;
import com.company.booking.model.dto.room.RoomRs;
import com.company.booking.model.entity.Room;
import com.company.booking.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;

    @Transactional
    public RoomRs create (CreateRoomRq dto) {
        Room room = roomRepository.save(
                new Room(
                        dto.name().trim(),
                        dto.description().trim(),
                        dto.capacity()
        ));

        return new RoomRs(room.getId(), room.getName(), room.getCapacity());
    }

    public FullRoomRs getRoom (Long id) {
        Room room = roomRepository.findById(id).orElseThrow(() -> new RuntimeException("Room not found!"));
        return new FullRoomRs(
                room.getId(),
                room.getName(),
                room.getDescription(),
                room.getCreatedAt()
        );
    }
}