package assignment7q3;

public class Movie {
	    private String movieTitle;
	    private String director;
	    private double rating;
	    public Movie() {
	        this.movieTitle = "";
	        this.director = "";
	        this.rating = 0.0;
	    }
	    public Movie(String movieTitle, String director, double rating) {
	        this.movieTitle = movieTitle;
	        this.director = director;
	        this.rating = rating;
	    }
	    public void updateRating(double newRating) {
	        if (newRating >= 0.0 && newRating <= 10.0) {
	            this.rating = newRating;
	        }
	    }
	    public boolean isRecommended() {
	        return rating >= 7.5;
	    }
	    public String getMovieTitle() {
	        return movieTitle;
	    }

	    public String getDirector() {
	        return director;
	    }

	    public double getRating() {
	        return rating;
	    }
}
