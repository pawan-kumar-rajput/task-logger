package com.tasklogger.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.tasklogger.entity.Task;
import com.tasklogger.entity.User;
import com.tasklogger.service.TaskService;
import com.tasklogger.service.UserService;
import com.tasklogger.util.SecurityUtil;

@Controller
public class TaskController {

    @Autowired
    private UserService userService;
    @Autowired
    private TaskService taskService;

    @GetMapping({"/task", "/"})
    String taskView(Model model) {
        String username = SecurityUtil.getUserName();
        List<Task> taskList = taskService.findAllTaskByUsername(username);
        model.addAttribute("taskList", taskList);
        return "/html/task";
    }

    @PostMapping("/task/search")
    public String getTaskTable(@RequestBody Map<String, String> body, Model model) {
        String keyword = body.get("keyword");
        String username = SecurityUtil.getUserName();
        List<Task> taskList = taskService.findAllTaskByUsername(username, keyword);
        model.addAttribute("taskList", taskList);
        return "/fragment/task-list";
    }

    @GetMapping("/tasks/modal/add")
    public String getAddTaskModal(Model model) {
        model.addAttribute("modalTitle", "Add Task");
        model.addAttribute("task", new Task());
        return "fragment/task-modal";
    }

    @GetMapping("/tasks/modal/edit/{id}")
    public String getEditTaskModal(@PathVariable Integer id, Model model) {
        Task task = taskService.findTaskById(id).get();
        model.addAttribute("modalTitle", "Edit Task");
        model.addAttribute("task", task);
        return "fragment/task-modal";
    }

    @PostMapping({"/task"})
    ResponseEntity<Map<String, Object>> saveTask(@ModelAttribute Task task) {
        Map<String, Object> rmap = new HashMap<>();
        try {
            String username = SecurityUtil.getUserName();
            User user = userService.findUserByUsername(username);
            task.setUser(user);
            if (task.getId() == null) {
                Task savedTask = taskService.saveTask(task);
                rmap.put("status", "success");
                rmap.put("message", "Task Saved Successfully");
                rmap.put("data", savedTask);
            } else {
                taskService.updateTask(task);
                rmap.put("status", "success");
                rmap.put("message", "Task Updated Successfully");
                rmap.put("data", "");
            }
            return ResponseEntity.ok().body(rmap);
        } catch (Exception e) {
            e.printStackTrace();
            rmap.put("status", "error");
            rmap.put("message", "Error in Saving Task");
            rmap.put("data", "");
            return ResponseEntity.ok().body(rmap);
        }
    }

    @DeleteMapping({"/task/delete/{taskId}"})
    ResponseEntity<Map<String, Object>> deleteTask(@PathVariable Integer taskId) {
        Map<String, Object> rmap = new HashMap<>();
        try {

            int id = taskService.deleteTaskById(taskId);
            rmap.put("status", "success");
            rmap.put("message", "Task Deleted Successfully");
            rmap.put("data", id);
            return ResponseEntity.ok().body(rmap);
        } catch (Exception e) {
            e.printStackTrace();
            rmap.put("status", "error");
            rmap.put("message", "Error in Deleting Task");
            rmap.put("data", "");
            return ResponseEntity.ok().body(rmap);
        }
    }
}
