package algorithms;

public class Pyramids {


    public void draw1(){
        /**
         *
         * *
         * * *
         * * * *
         * * * * *
         * * * * * *
         */

        int rows = 5;
        for (int i = 1; i <= rows; ++i) {
            for (int j = 1; j <= i; ++j) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("----------------------END----------------------");

        /**
         * * * * *
         * * * *
         * * *
         * *
         *
         */

        for (int i = rows; i >= 1; --i) {
            for (int j = 1; j <= i; ++j) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("----------------------END----------------------");

        /**
                *
              * * *
            * * * * *
          * * * * * * *
        * * * * * * * * *
        */
        for(int i = 1; i <= rows; i++) {
            for(int space = 1; space <= rows - i; ++space) {
                System.out.print("  ");
            }

            for (int j = 1; j <= (2 * i - 1); ++j) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("----------------------END----------------------");

        /**
         * * * * * * * * *
          * * * * * * *
            * * * * *
              * * *
                *
         */
        for(int i = rows; i >= 1; --i) {
            for(int space = 1; space <= rows - i; ++space) {
                System.out.print("  ");
            }

            for (int j = 1; j <= (2 * i - 1); ++j) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        Pyramids p = new Pyramids();
        p.draw1();
    }

}