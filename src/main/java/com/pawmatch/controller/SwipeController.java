package com.pawmatch.controller;
import com.pawmatch.entity.Dog;
import com.pawmatch.entity.Match;
import com.pawmatch.repository.DogRepository;
import com.pawmatch.repository.LikeSwipeRepository;
import com.pawmatch.repository.MatchRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/swipe")
public class SwipeController {

    private final DogRepository dogRepository;
    private final LikeSwipeRepository likeSwipeRepository;
    private final MatchRepository matchRepository;

    public SwipeController(DogRepository dogRepository, LikeSwipeRepository likeSwipeRepository, MatchRepository matchRepository) {
        this.dogRepository = dogRepository;
        this.likeSwipeRepository = likeSwipeRepository;
        this.matchRepository = matchRepository;
    }

    @GetMapping("/feed/{dogId}")
    public List<Dog> getFeed(@PathVariable Long dogId) {
        return dogRepository.getSwipeFeed(dogId);
    }

    @GetMapping("/count-likes/{dogId}")
    public long countLikes(@PathVariable Long dogId) {
        return likeSwipeRepository.countLikesGiven(dogId);
    }

    @GetMapping("/dog/{dogId}")
    public List<Match> getMatches(@PathVariable Long dogId) {
        return matchRepository.findMatchesByDogId(dogId);
    }
}
