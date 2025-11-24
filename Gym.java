package gym_management;

public abstract class Gym {

    private String name;
    private int password;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }

    abstract void ageMen();
    abstract void exerciseMen(int ageGroup);

    abstract void ageWomen();
    abstract void exerciseWomen(int ageGroup);

}
