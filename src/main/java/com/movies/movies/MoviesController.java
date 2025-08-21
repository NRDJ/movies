package com.movies.movies;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class MoviesController {
        private List<Movies> movies = new ArrayList<>();

        public MoviesController() {
            movies.add(new Movies(1, "Interstellar", 2014,
            "Christopher Nolan", "Sci-Fi",
            "A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival."));

            movies.add(new Movies(2, "Parasite", 2019,
            "Bong Joon-ho", "Thriller",
            "Greed and class discrimination threaten the newly formed symbiotic relationship between the wealthy Park family and the destitute Kim clan."));

            movies.add(new Movies(3, "Gladiator", 2000,
            "Ridley Scott", "Action",
            "A former Roman General sets out to exact vengeance against the corrupt emperor who murdered his family and sent him into slavery."));

            movies.add(new Movies(4, "The Matrix", 1999,
            "Lana Wachowski, Lilly Wachowski", "Sci-Fi",
            "A computer hacker learns from mysterious rebels about the true nature of his reality and his role in the war against its controllers."));

            movies.add(new Movies(5, "Whiplash", 2014,
            "Damien Chazelle", "Drama",
            "A promising young drummer enrolls at a cut-throat music conservatory where his dreams of greatness are mentored by an instructor who will stop at nothing to realize a student's potential."));

            movies.add(new Movies(6, "Mad Max: Fury Road", 2015,
            "George Miller", "Action",
            "In a post-apocalyptic wasteland, Max teams up with a mysterious woman to flee from a tyrannical warlord and his army."));

            movies.add(new Movies(7, "The Social Network", 2010,
            "David Fincher", "Biography",
            "The story of Harvard student Mark Zuckerberg creating Facebook and the lawsuits that followed."));

            movies.add(new Movies(8, "Spirited Away", 2001,
            "Hayao Miyazaki", "Animation",
            "During her family's move to the suburbs, a sullen 10-year-old girl wanders into a world ruled by gods, witches, and spirits, where humans are changed into beasts."));
        }

        @GetMapping("/peliculas")
        public List<Movies> getmovies() {
            return movies;
        }
    
        @GetMapping("/peliculas/{id}")
        public Movies getMovies(@PathVariable int id) {
            for (Movies movie : movies) {
                if (movie.getId() == id) {
                    return movie;
                }
            }
            return null;
        }
}
