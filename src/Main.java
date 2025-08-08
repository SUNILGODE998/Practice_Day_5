import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        List<Integer> numbers= Arrays.asList(2,3,4,5,6);
//        List<Integer> Even=numbers.stream()
//                .filter(n->n%2==0)
//                .collect(Collectors.toList());
//        System.out.println(Even);

//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter Your Name: ");
//        String name=sc.nextLine();
//        System.out.println("Enter Your Role: ");
//        String role=sc.nextLine();
//        Roles r=new Roles(name,role);
//
//
//
////        String employees=['Devoloper','HR','AI/Ml']
//
//        if (r.getRole().equals("Dev")) {
//            List<String> dev = List.of("Dev", "HR", "AI/ML");
//            List<String> de = dev.stream()
//                    .filter(e -> e.equals("Dev"))
//                    .collect(Collectors.toList());
//
//            System.out.println("Welcome "+name+" "+"You are: " + de);
//        }
//        else if (r.getRole().equals("HR")) {
//            List<String> dev = List.of("Dev", "HR", "AI/ML");
//            List<String> de = dev.stream()
//                    .filter(e -> e.equals("HR"))
//                    .collect(Collectors.toList());
//
//            System.out.println("Welcome "+name+" "+"You are: " + de);
//
//        }
//        else if (r.getRole().equals("AI/ML")) {
//            List<String> dev = List.of("Dev", "HR", "AI/ML");
//            List<String> de = dev.stream()
//                    .filter(e -> e.equals("AI/ML"))
//                    .collect(Collectors.toList());
//
//            System.out.println("Welcome "+name+" "+"You are: " + de);
//
//        }


//        List<String> f=List.of("Apple","Banana","Jackfruit","Jamun");
//        long count=f.stream()
//                .filter(e->e.startsWith("J"))
//                .count();
//        System.out.println(count);


        List<Integer> in=Arrays.asList(1,2,3,3,4,4,4,5,6);
        List<Integer> d=in.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(d);

List<Employee> emp=Arrays.asList(
        new Employee("Sunil", "Dev",3000),
        new Employee("Sumit","Dev",4000)
);

List<Employee> sort=emp.stream()
        .sorted(Comparator.comparing(Employee::getSale))
        .collect(Collectors.toList());
        System.out.println(sort);



    }
};