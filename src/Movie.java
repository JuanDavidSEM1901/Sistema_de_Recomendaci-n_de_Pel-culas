public class Movie {
    String title;
    String genre;
    double rating;
    int votes;
    public Movie(String title, String genre, double rating, int votes) {
      this.title = title;
      this.genre = genre;
      this.rating = rating;
      this.votes = votes;
    }
    public String getTitle() {
      return title;
    }
    public String getGenre() {
      return genre;
    }
    public double getRating() {
      return rating;
    }
    public int getVotes() {
      return votes;
    }

    
}
