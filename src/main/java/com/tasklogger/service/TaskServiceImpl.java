package com.tasklogger.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tasklogger.entity.Task;
import com.tasklogger.repository.TaskRepository;
import com.tasklogger.util.SecurityUtil;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    TaskRepository taskRepository;

    @Override
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public int updateTask(Task task) {
        return taskRepository.updateTaskByIdAndUserName(task.getId(),
                task.getUser().getUsername(),
                task.getTitle(),
                task.getDescription(),
                task.getHoursSpent(),
                task.getTaskDate()
        );
    }

    @Override
    public Integer deleteTaskById(Integer id) throws EntityNotFoundException {
        if (taskRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException("Task with id " + id + " not found");
        }

        taskRepository.deleteTaskByIdAndUserName(id, SecurityUtil.getUserName());;
        return id;
    }

    @Override
    public List<Task> findAllTaskByUsername(String username) {
        return taskRepository.findAllTaskByUsername(username);
    }

    @Override
    public List<Task> findAllTaskByUsername(String username, String keyword) {
        return taskRepository.findAllTaskByUsername(username, keyword);
    }

    @Override
    public Optional<Task> findTaskById(Integer id) {
        return taskRepository.findById(id);
    }

}
