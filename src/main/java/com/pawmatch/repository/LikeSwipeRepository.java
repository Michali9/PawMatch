package com.pawmatch.repository;
import com.pawmatch.entity.LikeSwipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface LikeSwipeRepository extends JpaRepository<LikeSwipe, Long> {

    @Query("SELECT COUNT(l) FROM LikeSwipe l WHERE l.fromDog.id = :dogId AND l.value = 'like'")
    long countLikesGiven(@Param("dogId") Long dogId);
}
