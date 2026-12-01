package vn.rikkei.cinemabox.showtime;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ShowtimeService {
    private final ShowtimeRepository repository;

    public ShowtimeService(ShowtimeRepository repository) { this.repository = repository; }

    public List<ShowtimeResponse> listByMovie(Long movieId) {
        return repository.findByMovieIdOrderByStartTimeAsc(movieId).stream().map(ShowtimeResponse::from).toList();
    }
}