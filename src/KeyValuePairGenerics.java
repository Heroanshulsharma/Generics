class KeyValuePair<K, V>{

    private K key;
    private V value;

    public KeyValuePair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public V value() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public K key() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    @Override
    public String toString() {
        return "KeyValuePair{" +
                "key=" + key +
                ", value=" + value +
                '}';
    }
}

public class KeyValuePairGenerics {
    public static void main(String[] args) {


        KeyValuePair<String, Integer> nameAgePair = new KeyValuePair<>("Anshul", 26);
        System.out.println(nameAgePair);

        KeyValuePair<Integer, String > ageNamePair = new KeyValuePair<>(26, "Anshul");
        System.out.println(ageNamePair);
    }
}
