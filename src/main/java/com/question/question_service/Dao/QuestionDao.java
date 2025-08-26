package com.question.question_service.Dao;



import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.question.question_service.modal.Question;



@Repository
public interface QuestionDao extends JpaRepository<Question, Integer>
 {
List<Question> findByCategory(String category);

 @Query(value = "SELECT  q.id from  question q WHERE q.category=:category ORDER BY RAND() LIMIT :numQ",nativeQuery = true)
List<Integer> findRandomQuestionByCategory(String category, int numQ);
}
