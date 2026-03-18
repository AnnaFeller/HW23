import java.util.ArrayList;
import java.util.Comparator;


public class Movie {
    public String title;
    public int year;
    public double rating;


    public Movie(String title, int year, double rating) {
        super();
        this.title = title;
        this.year = year;
        this.rating = rating;
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(rating);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((title == null) ? 0 : title.hashCode());
        result = prime * result + year;
        return result;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Movie other = (Movie) obj;
        if (Double.doubleToLongBits(rating) != Double.doubleToLongBits(other.rating))
            return false;
        if (title == null) {
            if (other.title != null)
                return false;
        } else if (!title.equals(other.title))
            return false;
        if (year != other.year)
            return false;
        return true;
    }


    @Override
    public String toString() {
        return "Movie [title=" + title + ", year=" + year + ", rating=" + rating + "]";
    }


    public static void main(String[] args) {
        Movie[] movies = { new Movie("a", 2020, 4.0),
                new Movie("b", 2022, 4.5),
                new Movie("c", 2020, 3.0),
                new Movie("d", 2022, 4.5),
                new Movie("e", 2022, 3.5),
                new Movie("h", 2020, 3.0), };
        displayMoviesTitle(movies, 2022, 3.5);
        System.out.println("--------------------");
        displayMoviesTitle(movies, 2020, 3.0);
    }


    private static void displayMoviesTitle(Movie[] movies, int year, double rating) {
        ArrayList<Movie> list = new ArrayList<>();
        for (Movie m : movies) {
            if (m.year == year && m.rating >= rating)
                list.add(m);
        }
        list.sort(new Comparator<Movie>() {


            @Override
            public int compare(Movie o1, Movie o2) {
                int res = Double.compare(o2.rating, o1.rating);
                return res == 0 ? o1.title.compareTo(o2.title) : res;
            }
        });
        for (Movie m : list) {
            System.out.println(m.title);
        }


    }


}

