class Student
{
    private int Rollno;
    private String Name;
    private int Age;

    public Student(int Rollno,String Name,int Age)
    {
            this.Rollno=Rollno;
            this.Name=Name;
            this.Age=Age;
    }
     public int getRollno()
    {
        return Rollno;
    }   
      public void setRollno(int Rollno)
    {
        this.Rollno=Rollno;
    }
     public String getName()
    {
        return Name;
    }   
     public void setName(String Name)
    {
        this.Name=Name;
    }
     public int getAge()
    {
        return Age;
    }   
     public void setAge(int Age)
    {
        this.Age=Age;
    }

}
public class nobi
{

public static void main(String a[])
{
    Student obj=new Student(101, "Alice", 20);
    System.out.println(obj.getRollno()+" "+obj.getName()+" "+obj.getAge());
 }
}