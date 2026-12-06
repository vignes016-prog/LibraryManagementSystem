package LibraryManagement;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateBook {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("vikas");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            Books book = entityManager.find(Books.class, id);
            if (book == null) {
                System.out.println("Book not found");
            } else {
                entityTransaction.begin();
                book.setAvailability(false);   // commit pannum bodhu auto update
                entityTransaction.commit();
                System.out.println("Book updated");
            }
        } catch (Exception e) {
            if (entityTransaction.isActive()) {
                entityTransaction.rollback();
            }
            System.out.println("Update failed: " + e.getMessage());
        } finally {
            sc.close();
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
