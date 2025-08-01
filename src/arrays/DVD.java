package arrays;


import java.util.LinkedList;

public class DVD {


    public String name;
    public int releaseYear;
    public String director;

    public DVD(String name, int releaseYear, String director) {
        this.name = name;
        this.releaseYear = releaseYear;
        this.director = director;
    }

    @Override
    public String toString() {
        return "DVD{" +
            "name='" + name + '\'' +
            ", releaseYear=" + releaseYear +
            ", director='" + director + '\'' +
            '}';
    }

    public static void main(String[] arrays) {
        DVD[] dvdCollection = new DVD[15];
        DVD avengersDVD = new DVD("The Avengers", 2012, "Joss Whedon");
        dvdCollection[7] = avengersDVD;
        DVD incrediblesDVD = new DVD("The Incredibles", 2004, "Brad Bird");
        DVD findingDoryDVD = new DVD("Finding Dory", 2016, "Andrew Stanton");
        DVD lionKingDVD = new DVD("The Lion King", 2019, "Jon Favreau");

        dvdCollection[3] = incrediblesDVD;
        dvdCollection[9] = findingDoryDVD;
        dvdCollection[2] = lionKingDVD;

        DVD starWarsDVD = new DVD("Star Wars", 1977, "George Lucas");
        dvdCollection[3] = starWarsDVD;

        System.out.println(dvdCollection[7]);
        System.out.println(dvdCollection[10]);
        System.out.println(dvdCollection[3]);

        squareNumbers();
    }

    static void squareNumbers() {
        int[] squareNumbers = new int[10];
        for (int i = 0; i < 10; i++) {
            int square = (i + 1) * (i + 1);
            squareNumbers[i] = square;
        }
        for (int i = 0; i < 10; i++) {
            // Access and print what's at the i'th index.
            System.out.println(squareNumbers[i]);
        }

        for (int square : squareNumbers) {
            // Print the current value of square.
            System.out.println(square);
        }
    }

}
