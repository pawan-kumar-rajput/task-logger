package com.tasklogger.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.tasklogger.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Integer> {

    @Query("select t from Task t where t.user.username=:username")
    List<Task> findAllTaskByUsername(@Param("username") String username);

    @Query("select t from Task t where t.user.username=:username and t.title like concat('%',:keyword,'%')")
    List<Task> findAllTaskByUsername(@Param("username") String username, @Param("keyword") String keyword);

    @Modifying
    @Transactional
    @Query("delete from Task t where t.id=:id and t.user.username=:username")
    void deleteTaskByIdAndUserName(@Param("id") Integer id, @Param("username") String username);

    @Modifying
    @Transactional
    @Query("""
    update Task t 
    set t.title = :title, 
        t.description = :description, 
        t.hoursSpent = :hoursSpent, 
        t.taskDate = :taskDate
    where t.id = :id and t.user.username = :username
    """)
    int updateTaskByIdAndUserName(
            @Param("id") Integer id,
            @Param("username") String username,
            @Param("title") String title,
            @Param("description") String description,
            @Param("hoursSpent") Double hoursSpent,
            @Param("taskDate") LocalDate taskDate
    );
}
