package com.pm.notes.service;

import com.pm.notes.entity.Notes;
import com.pm.notes.entity.User;
import com.pm.notes.repository.NoteRepository;
import com.pm.notes.repository.UserRepository;
import com.pm.notes.util.JwtUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Service
public class NotesServiceImpl {
    private NoteRepository noteRepository;
    private UserRepository userRepository;
    private JwtUtil jwtUtil;

    public NotesServiceImpl(NoteRepository noteRepository, UserRepository userRepository ,JwtUtil jwtUtil) {
        this.noteRepository = noteRepository;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    public List<Notes> getAllNotes() {
        return noteRepository.findAll();
    }

    public Notes getNotesByUserId(Long userId) {
        return noteRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + userId));
    }

    public Notes createNote(Notes note, String token) {
       String username =jwtUtil.extractUsername(token.replace("Bearer ", ""));
        User user = userRepository.findByUserName("john")
                .orElseThrow(() -> new RuntimeException("User not found"));

        note.setUser(user);
        note.setUpdatedDate(LocalDate.now());
        note.setCreatedDate(LocalDate.now());
        return noteRepository.save(note);
    }

    public Notes updateNote(Long id,Notes note) {
        Notes notes = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + note.getId()));
        notes.setTitle(note.getTitle());
        notes.setContent(note.getContent());
        notes.setUpdatedDate(LocalDate.now());
        return noteRepository.save(notes);
    }

    public void deleteNote(Long id) {
        Notes notes = getNotesByUserId(id);
        noteRepository.delete(notes);
    }
}
