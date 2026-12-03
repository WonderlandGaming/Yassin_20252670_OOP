package javaapplication12;

import java.util.Scanner;

class Movie {
    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
    }

    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public void updateRating(double newRating) {
        rating = newRating;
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Movie[] arr = new Movie[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            String title = sc.nextLine();
            String dir = sc.nextLine();
            double rat = sc.nextDouble();
            arr[i] = new Movie(title, dir, rat);
        }
        if (n > 0) {
            double newRat = sc.nextDouble();
            arr[0].updateRating(newRat);
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i].getMovieTitle() + " " + arr[i].getDirector() + " " + arr[i].getRating() + " " + arr[i].isRecommended());
        }
    }
}

public class Assignment7Q3 {
    
}
