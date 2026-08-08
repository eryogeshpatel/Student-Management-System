import java.util.Scanner;
class StudentManagementSystem{
    static int studentCount=0;
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter No of student in the class : ");
        int studentNo=sc.nextInt();
        Student arr[]=new Student[studentNo];
        while(true)
        {
        System.out.println("1. Add Student\n2. View All Students\n3. Search Student\n4. Update Student\n5. Delete Student\n6. Calculate Average Marks\n7. Find Topper\n8. Exit\n\nEnter your choice:");
        int choice=sc.nextInt();
        switch(choice)
        {
            case 1:
                arr=addStudent(arr);
                break;
            case 2:
                viewStudent(arr);
                break;
            case 3:
                searchStudent(arr);
                break;
            case 4:
                updateStudent(arr);
                break;
            case 5:
                deleteStudent(arr);
                break;
            case 6:
                averageMarks(arr);
                break;
            case 7:
                findTopper(arr);
                break;
            case 8:
                return;
            default :
                System.out.println("Yogesh Patel");
        }
        }
         
    }
    //All functions 
    //...................Add Student Function........................
    static Student[] addStudent(Student arr[])
    {
        Scanner sc=new Scanner(System.in);
        while(studentCount<arr.length)
        {
            System.out.println("Enter Roll No of Student "+(studentCount+1));
            int rollNo=sc.nextInt();
            System.out.println("Enter Name of Student "+(studentCount+1));
            sc.nextLine();
            String name=sc.nextLine();
            System.out.println("Enter Marks of Student "+(studentCount+1));
            float marks=sc.nextFloat();
            Student obj=new Student(rollNo,name,marks);
            arr[studentCount]=obj;
            studentCount++;
            System.out.println("Student Added Successfully");
            System.out.println("Enter 1 : Add next Student \nEnter 0 : Go to Menu");
            int choiceMenu=sc.nextInt();
            if(choiceMenu!=1)
            {
                break;
            }
        }   
        if(studentCount==arr.length)
            {
                System.out.println("You have entered all student data");
                System.out.println("Press Enter for Go to Menu ");
                sc.nextLine();//for hold the screen
                sc.nextLine();
            }   
        return arr;

    }
    //............................View Student funtion....................
    static void viewStudent(Student arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("<----- All Students Record ----->")  ;
        if(studentCount==0)
        {
            System.out.println("\t No Record Found !");
        }
        for(int i=0;i<studentCount;i++)
        {
            arr[i].display();
        }
        System.out.println("Press Enter for Go to Menu ");
        sc.nextLine();//for hold the screen
        
        
    }
    //............................Search Student Funtion............................
    static void searchStudent(Student arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Roll no of student");
        int rollNo=sc.nextInt();
        boolean found=true;
        for(int i=0;i<studentCount;i++)
        {
            if(rollNo==arr[i].getRollNo())
            {
                arr[i].display();
                found=false;
                break;
            }
           
        }
        if(found)
        {
            System.out.println("No Record Found !");
        }
        System.out.println("Press Enter for Go to Menu ");
        sc.nextLine();//for hold the screen
        sc.nextLine();
    }
    //.............................Update Student Funtion......................
    static void updateStudent(Student arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Roll no of student");
        int rollNo=sc.nextInt();
        boolean found=true;
        for(int i=0;i<studentCount;i++)
        {
            if(rollNo==arr[i].getRollNo())
            {
                arr[i].display();
                found=false;
                System.out.println("Enter 1: For update Name  \nEnter 2: For Update Marks \nEnter 3: For update both name and marks \nEnter 4: Don't want to update");
                int updatechoice=sc.nextInt();
                if(updatechoice==1||updatechoice==3)
                {
                    System.out.println("Enter New Name ");
                    sc.nextLine();
                    String name=sc.nextLine();
                    arr[i].setName(name);
                    System.out.println("Name updated Successfully");
                }
                if(updatechoice==2||updatechoice==3)
                {
                    System.out.println("Enter New Marks");
                    float marks=sc.nextFloat();
                    arr[i].setMarks(marks);
                    System.out.println("Marks updated Successfully");

                }
                if(updatechoice!=1&&updatechoice!=2&&updatechoice!=3){
                    break;
                }
                break;
            }
        }
        if(found)
        {
            System.out.println("No Record Found !");
        }
        System.out.println("Press Enter for Go to Menu ");
        sc.nextLine();//for hold the screen
        sc.nextLine();
    }
    //.....................delete student function........................
    static void deleteStudent(Student arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Roll no of student");
        int rollNo=sc.nextInt();
        boolean found=true;
        for(int i=0;i<studentCount;i++)
        {
            if(rollNo==arr[i].getRollNo())
            {
                arr[i].display();
                found=false;
                for(int j=i;j<studentCount;j++)
                {
                    if(j==studentCount-1)
                    {
                        arr[j]=null;
                        System.out.println("Record Deleted Successfully");
                        studentCount--;
                        break;
                    }
                    arr[j]=arr[j+1];
                }
                break;
            }
           
        }
        if(found)
        {
            System.out.println("No Record Found !");
        }
        System.out.println("Press Enter for Go to Menu ");
        sc.nextLine();
        sc.nextLine();

    }
    //...........................average function marks..........................................
    static void averageMarks(Student arr[])
    {
        Scanner sc=new Scanner(System.in);
        if(studentCount==0)
        {
            System.out.println("\t No Record Found !");
            return;
        }
        double sum=0.0;
        for(int i=0;i<studentCount;i++)
        {
            sum+=arr[i].getMarks();
        }
        double average=sum/studentCount;
        System.out.println("Average : "+average);
        System.out.println("Press Enter for go to Menu");
        sc.nextLine();
    }
    //...............topper funtion...........................
    static void findTopper(Student arr[])
    {
         Scanner sc=new Scanner(System.in);
        if(studentCount==0)
        {
            System.out.println("\t No Record Found !");
            System.out.println("Press Enter for go to Menu");
            sc.nextLine();
            return;
        }
        int topperindex=0;
        float topper=arr[0].getMarks();
        for(int i=0;i<studentCount;i++)
        {
           if(topper<arr[i].getMarks()) 
           {
                topper=arr[i].getMarks();
                topperindex=i;
           }
        }
        System.out.println("Topper Details : ");
        arr[topperindex].display();
        System.out.println("Press Enter for go to Menu");
        sc.nextLine();
    
    }
}