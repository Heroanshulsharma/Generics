class MyGenericException extends Exception{
    public <T> MyGenericException(T value){
        super("Exception related to value "+ value.toString() + " of type " + value.getClass().getName());
    }
}

public class GenericException {

    public static void main(String[] args) {

        try {
            throw new MyGenericException("String ka exception de dia yeah");
        }catch (MyGenericException e){
            System.out.println("Exception mili " + e.getMessage());
        }
        try {
            throw new MyGenericException(5);
        }catch (MyGenericException e){
            System.out.println("Exception mili " + e.getMessage());
        }

    }
}
