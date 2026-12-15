import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Learner{
    int id;
    String name;
    int xp;
    int age;

    //default constructor
    public Learner(){

    }

    //parameterized constructor
    public Learner(int id, String name, int xp, int age){
        this.id = id;
        this.name = name;
        this.xp = xp;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Learner " + "id=" + id + ", name=" + name + ", xp=" + xp +", age=" + age;
    }
}

public class SimpleLMS {
    static List<Learner> learnerList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        int choice;
        do{
            System.out.println("=================== Welcome to LMS System =======================");
            System.out.println("====Choose a option from the menu===");
            System.out.println(" 1. Add a learner \n 2. Print all the learners \n 3. Average xp \n 4. Exit");
            choice = Integer.parseInt(sc.next());
            switch (choice){
                case 1:
                    addLearner();
                    break;
                case 2:
                    displayLearners();
                    break;
                case 3:
                    calculateAvgXP();
                    break;
                default:
                    System.out.println("GoodBye! See you next time");
            }
        }while(choice < 4);
    }

    public static void addLearner(){
        System.out.println("====Add Learner====");
        System.out.println("Enter details");
        System.out.println("Enter id:");
        Learner learner = new Learner();
        learner.id = sc.nextInt();
        System.out.println("Enter name:");
        sc.nextLine();
        learner.name = sc.nextLine();
        System.out.println("Enter XP:");
        learner.xp = sc.nextInt();
        System.out.println("Enter Age:");
        learner.age = sc.nextInt();
        if(learner.age < 18 || learner.age >100){
            System.out.println("Invalid age. Please enter age between 18 and 100");
            return;
        }
        System.out.println("Learner Created Successfully!!!");
        learnerList.add(learner);
    }

    public static void displayLearners(){
        if(learnerList.isEmpty()){
            System.out.println("No learners enrolled yet!");
            return;
        }
        System.out.println("======== Learners List: =========");
        for(Learner l: learnerList){
            System.out.println(l);
        }
    }

    public static void calculateAvgXP(){
        if(learnerList.isEmpty()){
            System.out.println("No learners enrolled yet!");
            return;
        }
        double sumXp = 0.0;
        for(Learner l: learnerList){
            sumXp += l.xp;
        }
        double avgXp = sumXp / learnerList.size();
        System.out.println("Average XP of all learners: "+ avgXp);
    }
}
