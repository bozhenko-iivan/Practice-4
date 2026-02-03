public class B extends A {
    @Override
    public void process(Object o) {
        System.out.println("B object");
    }

    public void process2(String s) {
        System.out.println("B string");
    }
}
