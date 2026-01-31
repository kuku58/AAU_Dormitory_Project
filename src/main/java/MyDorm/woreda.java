package MyDorm;

public enum woreda {
    NUM_01("01"),
    NUM_02("02"),
    NUM_03("03");

    private final String value;

    woreda(String value) {
        this.value = value;
    }
    public String getValue() {
        return value;
    }

}
