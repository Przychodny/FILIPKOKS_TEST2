package zadanie1;

import java.util.ArrayList;
import java.util.List;

public class Mother {
    private int id;
    private String name;
    private int age;
    private List<Child> listOfChildren;

    public Mother(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.listOfChildren = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<Child> getListOfChildren() {
        return listOfChildren;
    }

    public void addChild(Child child) {
        if (!listOfChildren.contains(child)) {
            listOfChildren.add(child);
        }
    }

    @Override
    public String toString() {
        return "Mother{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", listOfChildren=" + (listOfChildren != null ? listOfChildren.size() : 0) +
                '}';
    }
}
