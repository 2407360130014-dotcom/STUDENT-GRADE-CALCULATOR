import java.util.Scanner;

public class Task_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Total subject is 5 and marks obtained (out of 100) in each subject.");
        System.out.print("Hindi Marks: ");
        int h = sc.nextInt();
        System.out.print("English  Marks: ");
        int e = sc.nextInt();
        System.out.print("Chemistry Marks: ");
        int c = sc.nextInt();
        System.out.print("Physics Marks: ");
        int p = sc.nextInt();
        System.out.print("Math Marks: ");
        int m = sc.nextInt();
        float total_marks  = m+p+c+e+h;
        System.out.println("Total Marks is "+total_marks);
        float Average_percentage = total_marks/5;
        System.out.println("Average percentage "+Average_percentage);
        if (Average_percentage == 100) {
            System.out.print("Grade O");
        }
        else if (100 > Average_percentage && Average_percentage >= 90) {
             System.out.print("Grade A+");
        } else if (90 > Average_percentage && Average_percentage >= 80) {
             System.out.print("Grade A");
        } else if (80 > Average_percentage && Average_percentage >= 70) {
             System.out.print("Grade B+");
        } else if (70 > Average_percentage && Average_percentage >= 60) {
             System.out.print("Grade B");
        } else if (60 > Average_percentage && Average_percentage >= 50) {
             System.out.print("Grade C+");
        } else if (50 > Average_percentage && Average_percentage >= 40) {
             System.out.print("Grade C");
        } else if (40 > Average_percentage && Average_percentage >= 33) {
             System.out.print("Grade D");
        } else if (33 > Average_percentage && Average_percentage >= 0) {
             System.out.print("F ");
        }
       

    }
}
