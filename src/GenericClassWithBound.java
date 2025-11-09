class BoundedClass<N extends Number>{
    N data;

    public N data() {
        return data;
    }

    public void setData(N data) {
        this.data = data;
    }
}

public class GenericClassWithBound {
    public static void main(String[] args) {

        BoundedClass<Integer> integerBoundedClass= new BoundedClass<>();
        integerBoundedClass.setData(5);
        System.out.println(integerBoundedClass.data);

//        BoundedClass<String> stringBoundedClass = new BoundedClass<>(); -> Not possible because String dn extend Number

    }
}
