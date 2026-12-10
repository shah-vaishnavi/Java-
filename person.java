// create a throw and throws an exception in java
// public class exc

public class Person {
    
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void setAge(int age) throws IllegalArgumentException, NullPointerException, exc {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (age == 0) {
            throw new NullPointerException("Age cannot be zero");
        }
        if (age > 150) {
            throw new exc("Age cannot be greater than 150");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}

public class exc extends Exception {
    public exc(String message) {
        super(message);
    }
}
