package com.example.taskmanagerapi.dto;

import com.example.taskmanagerapi.entities.NoteEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateNoteResponseDTO {
    private NoteEntity note;
    private Integer taskId;
}
