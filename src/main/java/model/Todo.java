package model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name = "todos")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "todo_id")
    private int todoId;  // ID필드

    @Column(nullable = false)
    private String title;

    @Lob // 내용이 길 수 도 있엇
    private String content;

    private LocalDateTime createDate; // 작성일 년월일

    private boolean completed = false;
    private LocalDate dueDate;

    // 관계 추가
    // FetchType.LAZY : User 정보가 필요할 때만 가져옴
    // nullable = false : 모든 Todo는 반드시 주인이 있어야 함
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false) // DB저장될 외래키 FK
    private User user;

  /*  // 관계추가 : Todo는 카테고리에 여러개 들어갈 수 있음
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;*/

    protected Todo() {}

    //개발생성자
    public Todo(String title, String content,  LocalDate dueDate, User user, boolean completed) {
        this.title = title;
        this.content = content;
        this.dueDate = dueDate;
        this.user = user;
//      this.category = category;
        this.completed = completed;
    }

    public int getTodoId() {
        return todoId;
    }

    public void setTodoId(int todoId) {
        this.todoId = todoId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }


    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public User getUser() {return user; }
    public void setUser(User user) {

        if (this.user != null) {
            this.user.getTodos().remove(this);
        }
        this.user = user;

        if (user != null && !user.getTodos().contains(this)) {
            user.getTodos().add(this);
        }
    }

//    public Category getCategory() {return category; }
//    public void setCategory(Category category) {

/*        // 기존 관계 제거
        if(this.category != null) {
            this.category.getTodos().remove(this);
        }
        this.category = category;

        // 새 관계 추가
        if (category != null && !category.getTodos().contains(this)) {
            category.getTodos().add(this);
        }
    }*/

    @PrePersist
    public void prePersist() {
        this.createDate = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Todo{" +
                "todoId=" + todoId +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", createDate=" + createDate +
                ", completed=" + completed +
                ", dueDate=" + dueDate +
                ", userId=" + (user != null ? user.getUserId() : "null") + // Lazy 로딩회피
//                ", categoryId=" + (category != null ? category.getCategoryId() : "null") + // Lazy 로딩회피
                '}';
    }
}

