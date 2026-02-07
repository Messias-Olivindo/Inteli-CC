public class RightTriangle {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);

        if ( a < 0 || b < 0 || c < 0){
            System.out.println(false);
        }

        if (a > b && a > c) {
            System.out.println(checkRightTriangle(b, c, a));
        } else if (b > a && b > c) {
            System.out.println(checkRightTriangle(a,c,b));
        } else if (c > a && c > b) {
            System.out.println(checkRightTriangle(a,b,c));
        }
    }

    private static boolean checkRightTriangle( int a, int b, int c){
        return ((a * a) + (b * b)) == (c * c);
    }
}
