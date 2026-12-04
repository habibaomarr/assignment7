package assignment7q3;
import java.util.Scanner;
public class Assignment7q3 {
	public static void main(String[] args) {
		        Scanner input = new Scanner(System.in);
		        System.out.print("Enter the number of movies: ");
		        int count = input.nextInt();
		        Movie[] movies = new Movie[count];
		        for (int i = 0; i < count; i++) {
		            System.out.println("Enter details for Movie " + (i + 1) + ":");
		            input.nextLine(); 
		            System.out.print("Movie Title: ");
		            String title = input.nextLine();
		            System.out.print("Director: ");
		            String director = input.nextLine();
		            System.out.print("Rating (0 - 10): ");
		            double rating = input.nextDouble();
		            movies[i] = new Movie(title, director, rating);
		        }
		        if (count > 0) {
		            System.out.print("Enter new rating (0 - 10) for Movie 1 (" + movies[0].getMovieTitle() + "): ");
		            double newRating = input.nextDouble();
		            movies[0].updateRating(newRating);
		        }
		        System.out.println(" All Movies Summary ");
		        for (int i = 0; i < movies.length; i++) {
		            Movie m = movies[i];
		            System.out.println("Movie " + (i + 1) + ":");
		            System.out.println("  Title: " + m.getMovieTitle());
		            System.out.println("  Director: " + m.getDirector());
		            System.out.println("  Rating: " + m.getRating());
		            System.out.println("  Recommended? " + m.isRecommended());
		        }

		    }
		}



