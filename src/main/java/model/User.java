package model;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users1")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name ="user_id") // DB컬럼
    private int userId;

    @Column(name = "user_name",nullable = false,unique = true) // 이름은 필수, 로그인 중복 X
    private String username;

    @Column(name = "password",nullable = false)
    private String password;

    /*
    *  관계추가 : 한명은 User는 여러개의 Todo 가능
    *  mappedBy = "user" : Toto 클래스에 있는 'user'필드가 진짜 주인(나는 읽기 전용)
    * cascade = CascadeType.All : User 저장 / 삭제시 Toto도 함꼐 처리
    * orphanRemoval = true : User의 boards 목록에서 Board가 제거되면 DB에서도 삭제
    * */
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Todo> todos = new ArrayList<>();// User가 가진 Todo 목록

    //생성자
    protected User() {}

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Todo> getTodos() {
        return todos;
    }

    public void addTodo(Todo todo) {
        this.todos.add(todo);
        todo.setUser(this); // 양방향 관계 설정 시 필수
    }
    public void removeTodo(Todo todo) {
        this.todos.remove(todo);
        todo.setUser(null); // 양방향 관계 설정 시 필수
    }
}