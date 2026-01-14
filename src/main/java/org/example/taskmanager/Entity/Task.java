package org.example.taskmanager.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {

     @Id
     @GeneratedValue(strategy= GenerationType.IDENTITY)
     private long id;
    @Column(nullable=false)
    private String taskName;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="usersId")
    private Users user;

}
