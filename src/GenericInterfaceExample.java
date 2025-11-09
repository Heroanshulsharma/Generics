interface Container<T> {

    void  add(T item);

    T get();

}
class ContainerClass<T> implements Container<T>{

    private T item;

    @Override
    public void add(T item) {
    this.item=item;
    }

    @Override
    public T get() {
        return item;
    }
}


public class GenericInterfaceExample {

    public static void main(String[] args) {
        ContainerClass<String> stringContainerCLass = new ContainerClass<>();
        stringContainerCLass.add("String");
        System.out.println(stringContainerCLass.get());

        ContainerClass<Integer> integerContainerClass = new ContainerClass<>();
        integerContainerClass.add(5);
        System.out.println(integerContainerClass.get());
    }
}
