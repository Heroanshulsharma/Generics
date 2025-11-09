
class Box<E>{

    private E data;

    public E data() {
        return data;
    }

    public Box<E> setData(E data) {
        this.data = data;
        return this;
    }
}
public class GenericClassExample {

    public static void main(String[] args) {

        Box<Integer> integerBox = new Box<>();
        integerBox.setData(5);
        System.out.println(integerBox.data());

        Box<String> stringBox = new Box<>();
        stringBox.setData("String");
        System.out.println(stringBox.data());
    }
}