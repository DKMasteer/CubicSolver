public class Main {
    public static void main(String[] args) {
        Cubic cube = new Cubic();
        IO.println(cube);
        cube.rotate("L", 1);
        IO.println();
        IO.println(cube);
    }
}