public class paterns {
    public static void hallow_rectangle(int totrows, int totCols) {
        // outer loop
        for (int i = 1; i <= totrows; i++) {
            // inner loop
            for (int j = 1; j <= totCols; j++) {
                // cells i,j
                if (i == 1 || i == totrows || j == 1 || j == totCols) {
                    // boundary cells
                    System.out.print("*" + " ");
                } else {
                    System.out.print(" " + " ");
                }
            }
            System.out.println();
        }
    }

    public static void inverted_rotated_half_pyramid(int n) {
        // outer
        for (int i = 1; i <= n; i++) {

            // inner
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // star
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();

        }
    }

    public static void inverted_half_prymid_with_numbers(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i + 1); j++) {
                System.out.print(j);
            }
            System.out.println();
        }

    }

    public static void floydsTriangle(int n) {
        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num);
                num++;
            }
            System.out.println();
        }
    }

    public static void binTrriangle(int n) {
        for (int i = 1; i <= n; i++) {
            // inner
            for (int j = 1; j <= i; j++) {
                // print 0 or 1
                if ((i + j) % 2 == 0) { // even
                    System.out.print(1);
                } else { // odd
                    System.out.print(0);
                }
            }
            System.out.println();
        }
    }

    public static void butterflyPattern(int n) {
        for (int i = 1; i <= n; i++) {
            // inner
            // star
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            // space
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" " + " ");
            }
            // star
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {
            // inner
            // star
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            // space
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" " + " ");
            }
            // star
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }

    }

    public static void solidRombus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void hollowRombus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void diamondPattern(int n) {
        // first half
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // second half

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        diamondPattern(4);
        hollowRombus(7);
        butterflyPattern(10);
        binTrriangle(10);
        floydsTriangle(10);
        inverted_half_prymid_with_numbers(5);
        inverted_rotated_half_pyramid(40);
        hallow_rectangle(4, 5);
    }
}
