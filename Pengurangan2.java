public class Pengurangan2 {
    public static void main(String[] args) {
        int w, x, y, z;
        x = 5;
        w = 5;
        y = 8 - x--;
        z = 8 - --w;

        System.out.println("Nilai w : " + w + "\nnilai x : " + x);
        System.out.println("Nilai y : " + y + "\nnilai z : " + z);
    }
}
