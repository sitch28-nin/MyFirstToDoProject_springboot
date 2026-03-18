package com.sitch.model;
import jakarta.persistence.*;
@Entity
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id ;
    private String title ;
    private boolean completed ;

    public void setId(Long id) {this.id = id ;}
    public Long getId() {return id ;}
    public void setTitle(String title) {this.title = title ;}
    public String getTitle() {return title ;}
    public boolean isCompleted() {return completed ;}
    public void setCompleted(boolean completed) {this.completed = completed ;}
}
