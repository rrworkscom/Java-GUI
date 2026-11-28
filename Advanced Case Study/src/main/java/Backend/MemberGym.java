package Backend;

public class MemberGym {

    private String name;
    private int age;
    private String packages;

    public MemberGym(String name, int age, String packages) {
        this.name = name;
        this.age = age;
        this.packages = packages;
    }
    
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPackage() {
        return packages;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPackage(String packages) {
        this.packages = packages;
    }
}
