import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import model.Todo;
import model.User;

import java.time.LocalDate;

public class Application {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-config");
        EntityManager em = emf.createEntityManager();

        EntityTransaction tx = em.getTransaction();
        tx.begin();

        try {

            User newUser = new User("user", "user");

            Todo firstTodo = new Todo(
                    "JPA 마스터하기",
                    "Todo리스트를 만들기",
                    LocalDate.now().plusDays(15),
                    newUser,
                    false
            );

            newUser.addTodo(firstTodo);

            em.persist(newUser);

            System.out.println("---등록 성공---");
            System.out.println("등록된 User ID : " + newUser.getUserId());
            System.out.println("등록된 Todo ID : " + firstTodo.getTodoId());
            System.out.println("Todo의 주인 User 이름 : " + firstTodo.getUser().getUsername());

            tx.commit();
            System.out.println("---저장 완료---");

        } catch (Exception e) {
            System.out.println("!!! 실패 - 롤백을 합니다 !!!");
            tx.rollback();
            e.printStackTrace();

        } finally {
            em.close();
            System.out.println("----종료----");
        }
    }
}
