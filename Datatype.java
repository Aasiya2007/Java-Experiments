public class Datatype {
    public static void main(String X[]) {

        int val = Integer.SIZE;
        int val2 = Float.SIZE;
        int val3 = Character.SIZE;

        System.out.println("int=" + val + " bit");
        System.out.println("int=" + val / 8 + " byte");

        System.out.println("float=" + val2 + " bit");
        System.out.println("float=" + val2 / 8 + " byte");

        System.out.println("character=" + val3 + " bit");
        System.out.println("character=" + val3 / 8 + " byte");
    }
}
