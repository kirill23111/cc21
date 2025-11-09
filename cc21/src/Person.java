import java.util.OptionalInt;

public class Person {
    protected final String name;
    protected final String surname;
    protected OptionalInt age = OptionalInt.empty();
    protected String address;

    // Конструктор с обязательными полями
    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    // Конструктор с возрастом
    public Person(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = OptionalInt.of(age);
    }

    public boolean hasAge() {
        return age.isPresent();
    }

    public boolean hasAddress() {
        return address != null && !address.isEmpty();
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public OptionalInt getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void happyBirthday() {
        if (hasAge()) {
            age = OptionalInt.of(age.getAsInt() + 1);
        } else {
            System.out.println("Возраст неизвестен — нельзя отпраздновать день рождения!");
        }
    }

    public PersonBuilder newChildBuilder() {
        PersonBuilder builder = new PersonBuilder();
        builder.setSurname(this.surname);
        if (this.hasAddress()) builder.setAddress(this.address);
        builder.setAge(0);
        return builder;
    }

    @Override
    public String toString() {
        String info = name + " " + surname;
        if (hasAge()) info += ", возраст: " + age.getAsInt();
        if (hasAddress()) info += ", адрес: " + address;
        return info;
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + surname.hashCode();
        result = 31 * result + (age.isPresent() ? age.getAsInt() : 0);
        result = 31 * result + (address != null ? address.hashCode() : 0);
        return result;
    }
}
