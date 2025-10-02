package es.unileon.prg1.basics;

class Person {

    private String name;
    private String address;

    Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    String getAddress(){
        return this.address;
    }

    void set(String address) {
        this.address = address;
    }

    public String toString() {
        return this.name + " - " + this.address;
    }

}
