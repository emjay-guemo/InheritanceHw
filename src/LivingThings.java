public class LivingThings extends Things {
    public int age;
    public String name;
    public boolean isAlive;

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name){
        this.name = name;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public String toStringAgeName() {
        return "Name: " + name + " is " + age + " years old and is a " ;
    }
}

