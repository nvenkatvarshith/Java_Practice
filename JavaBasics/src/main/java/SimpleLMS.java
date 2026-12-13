import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Learner{
    int id;
    String name;
    int xp;

    //default constructor
    public Learner(){

    }

    //parameterized constructor
    public Learner(int id, String name, int xp){
        this.id = id;
        this.name = name;
        this.xp = xp;
    }

    @Override
    public String toString() {
        return "Learner " + "id=" + id + ", name=" + name + ", xp=" + xp;
    }
}

public class SimpleLMS {
    public static void main(String[] args){
        int choice;
        Scanner sc = new Scanner(System.in);
        List<Learner> learnerList = new ArrayList<>();
        do{
            System.out.println("=================== Welcome to LMS System =======================");
            System.out.println("====Choose a option from the menu===");
            System.out.println(" 1. Add a learner \n 2. Print all the learners \n 3. Average xp \n 4. Exit");
            choice = Integer.parseInt(sc.next());
            switch (choice){
                case 1:
                    System.out.println("====Add Learner====");
                    System.out.println("Enter details");
                    System.out.println("Enter id:");
                    Learner learner = new Learner();
                    learner.id = sc.nextInt();
                    System.out.println("Enter name:");
                    learner.name = sc.next();
                    System.out.println("Enter XP:");
                    learner.xp = sc.nextInt();
                    System.out.println("Learner Created Successfully!!!");
                    learnerList.add(learner);
                    break;
                case 2:
                    System.out.println("======== Learners List: =========");
                    for(Learner l: learnerList){
                        System.out.println(l);
                    }
                    break;
                case 3:
                    double sumXp = 0.0;
                    for(Learner l: learnerList){
                        sumXp += l.xp;
                    }
                    double avgXp = sumXp / learnerList.size();
                    System.out.println("Average XP of all learners: "+ avgXp);
                    break;
                default:
                    System.out.println("GoodBye! See you next time");
            }
        }while(choice != 4);
    }
}
