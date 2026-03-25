package com.example.taskReminder.Repository;

import com.example.taskReminder.model.Taskmodel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskRepository {

    private final JdbcTemplate jdbcTemplate;

    public TaskRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    //Add data

    public void addTask(Taskmodel taskmodel){
        String sql = "INSERT INTO taskreminder(title,description,status) VALUES(?,?,?)";

        jdbcTemplate.update(sql,
                taskmodel.getTitle(),
                taskmodel.getDescription(),
                taskmodel.getStatus());
    }


  //Get data
    public List<Taskmodel> getTask(){
        String sql = "SELECT * FROM taskreminder";

        return jdbcTemplate.query(sql,(rs, rowNum) -> {
            Taskmodel task = new Taskmodel();

            task.setId(rs.getInt("id"));
            task.setTitle(rs.getString("title"));
            task.setDescription(rs.getString("Description"));
            task.setStatus(rs.getString("status"));

            return task;
        });
    }

    //Update task

    public void updateTask(int id, Taskmodel taskmodel){
        String sql = "UPDATE task SET title=?, description=? , due_date=? , status=?";
    jdbcTemplate.update(sql,taskmodel.getTitle(),
            taskmodel.getDescription(),
            taskmodel.getDueDate(),
            taskmodel.getStatus(),id);
    }

    //delete data
    public void deleteTask(int id){
        String sql = "DELETE from task where id=?";

        jdbcTemplate.update(sql,id);
    }

}
