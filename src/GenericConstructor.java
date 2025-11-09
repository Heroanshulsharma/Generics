

public class GenericConstructor {

    public <T> GenericConstructor(T value){

        System.out.println(value);
    }

    public static void main(String[] args) {

        GenericConstructor constructor = new GenericConstructor("String");
        GenericConstructor constructor2 = new GenericConstructor(2.2);
        GenericConstructor constructor3 = new GenericConstructor(7);


    }

}
