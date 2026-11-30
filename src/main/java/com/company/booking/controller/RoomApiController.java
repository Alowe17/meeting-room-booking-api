package com.company.booking.controller;

import com.company.booking.model.dto.room.CreateRoomRq;
import com.company.booking.model.dto.room.RoomRs;
import com.company.booking.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}