package com.tasklogger.service;
import java.util.List;
import java.util.Optional;

import com.tasklogger.entity.Task;

public interface  TaskService {
    Task saveTask(Task task);
    int updateTask(Task task);
    Integer deleteTaskById(Integer Id);
    List<Task> findAllTaskByUsername(String userName);
    List<Task> findAllTaskByUsername(String username,String keyword);
    Optional<Task> findTaskById(Integer id);
}
