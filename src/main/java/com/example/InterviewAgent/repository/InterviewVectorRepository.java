package com.example.InterviewAgent.repository;

import com.example.InterviewAgent.entity.InterviewVectorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface InterviewVectorRepository extends JpaRepository<InterviewVectorEntity, Long> {

	@Modifying
	@Transactional
	@Query(value = """
	    INSERT INTO interview_vector 
	    (content, embedding, experience_level, topic)
	    VALUES (:content, CAST(:embedding AS vector), :level, :topic)
	    """, nativeQuery = true)
	void insertWithEmbedding(@Param("content") String content,
							 @Param("embedding") String embedding,
							 @Param("level") String level, @Param("topic") String topic);


	@Query(value = """
        SELECT * FROM interview_vector
        ORDER BY embedding <-> CAST(:embedding AS vector)
        LIMIT :topK
        """, nativeQuery = true)
	List<InterviewVectorEntity> findTopK(@Param("embedding") String queryEmbedding, @Param("topK") int topK);
}
