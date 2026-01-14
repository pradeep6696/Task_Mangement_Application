package org.example.taskmanager.ServiceImp;

import org.example.taskmanager.DTOs.TaskDto;
import org.example.taskmanager.Entity.Task;
import org.example.taskmanager.Entity.Users;
import org.example.taskmanager.Exceptions.ApiException;
import org.example.taskmanager.Exceptions.TaskNotFound;
import org.example.taskmanager.Exceptions.UserNotFound;
import org.example.taskmanager.Repository.TaskRepo;
import org.example.taskmanager.Repository.UserRepo;
import org.example.taskmanager.Service.TaskService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskServiceImp implements TaskService {
     @Autowired
     private ModelMapper modelMapper;  //to convert dto to entity and vice versa
     @Autowired
     private UserRepo userRepo; // for finding the user exists or not
     @Autowired
     private TaskRepo taskRepo ;// to store the task into the db



     @Override
    public TaskDto saveTask(long usersId, TaskDto taskDto) {
         // here it is saying that if the userId exists then add the task in the db
         Users user=userRepo.findById(usersId).orElseThrow(
                 ()->new UserNotFound(String.format("userid %d not found",usersId))
         );
         // conversion of dto to entity for savind in db using model mapper
         Task task= modelMapper.map(taskDto,Task.class);
         //here we setting the task to the user
         task.setUser(user);
         //After setting the user, we are storing  the data  in Db
         Task savedTask=taskRepo.save(task);                // saved  in one varaible
         taskDto=modelMapper.map(savedTask,TaskDto.class); // conversion of entity to dto
         return taskDto;
    }

    @Override
    public List<TaskDto> getAllTasks(long usersId) {
           userRepo.findById(usersId).orElseThrow(()
                   ->new UserNotFound(String.format("userid %d not found",usersId))
           );
           List<Task> tasks=taskRepo.findAllByUserId(usersId);
           List<TaskDto> taskDtos=new ArrayList<>();
           for(Task task:tasks){
               TaskDto dto= modelMapper.map(task,TaskDto.class);
               taskDtos.add(dto);
           }
        return taskDtos;
    }

    @Override
    public TaskDto getTask(long usersId, long taskId) {
        Users user = userRepo.findById(usersId).orElseThrow(()->new UserNotFound(String.format("userid %d not found",usersId))
        );
        Task task=taskRepo.findById(taskId).orElseThrow(()->new TaskNotFound(String.format("Taskid %d not found",taskId))
        );
         if(user.getId()!=task.getUser().getId()){
             throw new ApiException(String.format("Taskid %d is not belong to userid %d",taskId,usersId));
         }
        return modelMapper.map(task,TaskDto.class);
    }

    @Override
    public void deleteTask(long userId, long taskId) {
        Users user =userRepo.findById(userId).orElseThrow(()->new UserNotFound(String.format("Userid %d not found",userId))
        );
        Task task=taskRepo.findById(taskId).orElseThrow(()->new TaskNotFound(String.format("Taskid %d not found",taskId))
        );
        if(user.getId()!=task.getUser().getId()){
            throw new ApiException(String.format("Taskid %d is not belong to userid %d",taskId,userId));
        }
        taskRepo.deleteById(taskId);
    }

}
