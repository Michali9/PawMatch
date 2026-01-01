package com.pawmatch.repository;
import com.pawmatch.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {

    @Query("SELECT m FROM Match m WHERE m.dog1.id = :dogId OR m.dog2.id = :dogId")
    List<Match> findMatchesByDogId(@Param("dogId") Long dogId);
}
