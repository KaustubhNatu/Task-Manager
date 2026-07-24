package com.example.taskmanagerapi.controllers;

import com.example.taskmanagerapi.dto.CreateNoteDTO;
import com.example.taskmanagerapi.dto.CreateNoteResponseDTO;
import com.example.taskmanagerapi.entities.NoteEntity;
import com.example.taskmanagerapi.service.NotesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks/{taskId}/notes")
public class NotesController {

    private final NotesService notesService;
    @Autowired
    public NotesController(NotesService notesService) {
        this.notesService = notesService;
    }

    @GetMapping("")
    public ResponseEntity<List<NoteEntity>> getNotes(@PathVariable Integer taskId) {
        var notes = notesService.getNotesForTask(taskId);
        return ResponseEntity.ok(notes);
    }

    @PostMapping("")
    public ResponseEntity<CreateNoteResponseDTO> addNote(
            @PathVariable Integer taskId,
            @RequestBody CreateNoteDTO body) {

        NoteEntity note = notesService.addNotesForTask(
                taskId,
                body.getTitle(),
                body.getBody());

        return ResponseEntity.ok(
                new CreateNoteResponseDTO(note, taskId)
        );
    }
}
