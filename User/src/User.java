public class User {
    /*
    public String name;     поля не должны быть видны только в классе
    public int age;
    */
    private String name;
    private int age;

    public User(String name, int age) {
        setName(name);
        setAge(age);
    }

    public void setName(String name) {
        if (name == "" || name == null)
            throw new IllegalArgumentException("Имя не может быть пустым");
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0 || age > 100)
            throw new IllegalArgumentException("Возраст должен быть в диапазоне 0-100");
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}