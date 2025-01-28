public class Vector {
    int x;

    public static String toString(Vector vector) {
        return "Vector{" +
                "x=" + vector.x +
                ", y=" + vector.y +
                '}';
    }

    int y;

    public Vector(){
        this.x = 0;
        this.y = 0;
    }

    public Vector(int x,int y) {
        this.x = x;
        this.y = y;
    }
}
