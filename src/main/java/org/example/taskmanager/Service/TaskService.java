package org.example.taskmanager.Service;

import org.example.taskmanager.DTOs.TaskDto;
import org.example.taskmanager.DTOs.UserDto;

import java.util.List;

public interface TaskService {
     TaskDto saveTask(long usersId, TaskDto taskDto);
     List<TaskDto> getAllTasks(long userId);
     TaskDto getTask(long usersId,long taskId);
     void deleteTask(long userId, long taskId);

}
