import java.util.List;

public class User {
  String name;
  List<Movie> watchedMovies; // Películas que ya vio

  public User(String name, List<Movie> watchedMovies) {
    this.name = name;
    this.watchedMovies = watchedMovies;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public List<Movie> getWatchedMovies() {
    return watchedMovies;
  }

  public void setWatchedMovies(List<Movie> watchedMovies) {
    this.watchedMovies = watchedMovies;
  }

  

}
