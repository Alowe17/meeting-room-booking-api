package com.company.booking.controller;

import com.company.booking.model.dto.room.CreateRoomRq;
import com.company.booking.model.dto.room.FullRoomRs;
import com.company.booking.model.dto.room.RoomRs;
import com.company.booking.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v0/rooms")
public class RoomApiController {
    private final RoomService roomService;

    @PostMapping
    public ResponseEntity<RoomRs> create (@RequestBody @Valid CreateRoomRq createRoomRq) {
        RoomRs room = roomService.create(createRoomRq);
        return ResponseEntity.status(HttpStatus.CREATED).body(room);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FullRoomRs> get (@PathVariable Long id) {
        FullRoomRs room = roomService.getRoom(id);
        return ResponseEntity.ok(room);
    }
}