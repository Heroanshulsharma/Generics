public class GenericMethods {
    public static void main(String[] args) {

        System.out.println(Operations.ADD.performOperation(5,6));
        System.out.println(Operations.MULTIPLY.performOperation(5.5, 6));
        System.out.println(Operations.SUBTRACT.performOperation(10,3));
        System.out.println(Operations.DIVISION.performOperation(5,5));
    }


}

enum Operations{
    ADD, SUBTRACT, MULTIPLY, DIVISION;

    public <T extends Number> Double performOperation(T value1, T value2){
        switch (this){
            case ADD -> {
                return value1.doubleValue() + value2.doubleValue();
            }
            case MULTIPLY -> {
                return value1.doubleValue() * value2.doubleValue();
            }
            case SUBTRACT -> {
                return value1.doubleValue()-value2.doubleValue();
            }
            case DIVISION -> {
                return value1.doubleValue()/value2.doubleValue();
            }
            default -> {
                return null;
            }
        }
    }

}