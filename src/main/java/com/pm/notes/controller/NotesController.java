package com.pm.notes.controller;

import com.pm.notes.dto.NoteRequest;
import com.pm.notes.entity.Notes;
import com.pm.notes.service.NotesServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/note")
public class NotesController {

    private static final Logger log = LoggerFactory.getLogger(NotesController.class);
    private NotesServiceImpl notesService;

    public NotesController(NotesServiceImpl notesService) {
        this.notesService = notesService;
    }

    @GetMapping
    public List<Notes> getAllNotes() {
        log.info("Getting all notes");
        return notesService.getAllNotes();
    }

    @GetMapping("/test")
    public String test() {
        return "Hello, authenticated user!";
    }

    @GetMapping("/{id}")
    public ResponseEntity<Notes> getNoteById(@PathVariable Long id) {
        return ResponseEntity.ok(notesService.getNotesByUserId(id));
    }

    @PostMapping("/add")
    public ResponseEntity<Notes> createNotes(@RequestBody Notes note,
                             @RequestHeader("Authorization")  String token) {

        Notes saveNotes = notesService.createNote(note, token);
        return ResponseEntity.ok(saveNotes);
    }

    @PutMapping("/{id}")
    public Notes updateNotes(@PathVariable Long id, @RequestBody Notes notes) {
        return notesService.updateNote(id, notes);
    }

    @DeleteMapping("/{id}")
    public void deleteNotes(@PathVariable Long id) {
        notesService.deleteNote(id);
    }
}
