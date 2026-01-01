package com.pawmatch.repository;
import com.pawmatch.entity.Dog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DogRepository extends JpaRepository<Dog, Long> {

    @Query("SELECT d FROM Dog d WHERE d.city = :city")
    List<Dog> findAllByCity(@Param("city") String city);

    @Query("SELECT d FROM Dog d WHERE d.owner.email = :email")
    List<Dog> findAllByOwnerEmail(@Param("email") String email);

    @Query("""
        SELECT d FROM Dog d
        WHERE d.id <> :dogId
        AND d.id NOT IN (
            SELECT l.toDog.id FROM LikeSwipe l WHERE l.fromDog.id = :dogId
        )
    """)
    List<Dog> getSwipeFeed(@Param("dogId") Long dogId);
}
