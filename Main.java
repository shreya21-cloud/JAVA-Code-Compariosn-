import java.util.*;

class Boy implements Comparable<Boy> {
    private String name;
    private int age;
    private String branch;

    public Boy(String name, int age, String branch){
        this.name = name;
        this.age = age;
        this.branch = branch;
    }

    public int compareTo(Boy b){
        return this.age - b.getAge();
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBranch() { return branch; }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Boy> list = new ArrayList<>();
        list.add(new Boy("Jatin",19,"CS"));
        list.add(new Boy("Kanhaiya",18,"CS"));
        list.add(new Boy("Ayush",24,"CS"));
        list.add(new Boy("Kartik",6,"CS"));
        list.add(new Boy("Sanat",13,"CS"));

        Collections.sort(list);

        for(Boy b: list){
            System.out.println(b.getName() + " " + b.getBranch() + " " + b.getAge());
        }
    }
}
