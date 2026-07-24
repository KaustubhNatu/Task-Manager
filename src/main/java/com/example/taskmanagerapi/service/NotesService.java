package com.example.taskmanagerapi.service;

import com.example.taskmanagerapi.entities.NoteEntity;
import com.example.taskmanagerapi.entities.TaskEntity;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class NotesService {
    private final TaskService taskService;
    private final HashMap<Integer, TaskNotesHolder> taskNotesHolder=new HashMap<>();

    public NotesService(TaskService taskService) {
        this.taskService = taskService;
    }

    static class TaskNotesHolder{
        protected int noteId=1;
        protected ArrayList<NoteEntity> notes= new ArrayList<>();
    }

    public List<NoteEntity> getNotesForTask(int taskId){
        TaskEntity task = taskService.getTaskById(taskId);
        if(task == null){
            return null;
        }
        if(taskNotesHolder.get(taskId)==null){
            taskNotesHolder.put(taskId, new TaskNotesHolder());
        }
        return taskNotesHolder.get(taskId).notes;
    }

    public NoteEntity addNotesForTask(int taskId, String title, String body) {

        TaskEntity task = taskService.getTaskById(taskId);

        if (task == null) {
            return null;
        }

        if (taskNotesHolder.get(taskId) == null) {
            taskNotesHolder.put(taskId, new TaskNotesHolder());
        }

        TaskNotesHolder holder = taskNotesHolder.get(taskId);

        NoteEntity note = new NoteEntity();
        note.setId(holder.noteId++);
        note.setTitle(title);
        note.setBody(body);

        holder.notes.add(note);

        return note;
    }
}
