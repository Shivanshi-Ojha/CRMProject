package repository;
import org.springframework.data.jpa.repository.JpaRepository;

import entities.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

}