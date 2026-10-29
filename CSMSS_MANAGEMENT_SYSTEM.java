public class CSMSS_MANAGEMENT_SYSTEM{
    public static void main(String args[]){
        
        // Student s1 = new Student("kaveri" , 21, "CSE" , 7);
        // Student s2 = new Student("srushti", 21, "VLSI");
        // s1.displayDetails();
        // s2.displayDetails();
        // Department d1 = new Department("CSE");
        // Faculty f1 = new Faculty("Kadam sir" , 40 , "CSE" , 50000);
        // f1.displayDetails();
        // f1.generateIdCard();
        // System.out.println(f1.calculateSalary(10000));
        // Faculty f2 = new Faculty("Vyas sir" , 50, "CSE" , 60000);
        // Faculty f3 = new Faculty("Kadam sir" , 40 , "CSE" , 50000);
        // Faculty f4 = new Faculty("Vyas sir" , 50, "CSE" , 60000);
        // Faculty f5 = new Faculty("Kadam sir" , 40 , "CSE" , 50000);
        // Faculty f6 = new Faculty("Vyas sir" , 50, "CSE" , 60000);
        // Faculty f7 = new Faculty("Kadam sir" , 40 , "CSE" , 50000);
        // Faculty f8 = new Faculty("Vyas sir" , 50, "CSE" , 60000);
        // Faculty f9 = new Faculty("Kadam sir" , 40 , "CSE" , 50000);
        // Faculty f10 = new Faculty("Vyas sir" , 50, "CSE" , 60000);
        // Faculty f11 = new Faculty("Vyas sir" , 50, "CSE" , 60000);
        // d1.addFaculty(f1);
        // d1.addFaculty(f2);
        // d1.addFaculty(f3);
        // d1.addFaculty(f4);
        // d1.addFaculty(f5);
        // d1.addFaculty(f6);
        // d1.addFaculty(f7);
        // d1.addFaculty(f8);
        // d1.addFaculty(f9);
        // d1.addFaculty(f10);
        // d1.addFaculty(f11);
        // d1.listFaculty();
        Staff a = new Staff("abs", 35, "Librarian", 1000, 40);
        a.displayDetails();
        System.out.println(a.calculateSalary(20));
    }
}
//---------INTERFACES-------------------------
interface Payable{
    double calculateSalary();
}
interface Identifiable{
    String	getId();
    void	generateIdCard();
}
//----------------ABSTRACT CLASS PERSON-----------
abstract class Person{
    private String name;
    private int age;
    private String id;
    final String UNIVERSITY_NAME = "CSMSS";
    static int 	totalPersonsCreated = 0;

    static int 	generateId(){
        return 1000 + totalPersonsCreated;
    }
    //-----------Constructors---------
    Person(){
        this("Unknown", 18);
    }
    Person(String name, int age){
        this.name = name;
        this.age = age;
        totalPersonsCreated++;
        this.id = "P" + generateId();
    }
    //-----------Getters-------------
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getId(){
        return id;
    }
    public String getUniversityName(){
        return UNIVERSITY_NAME;
    }
    //----------Setters---------
    void setName(String name){
        this.name = name;
    }
    void setAge(int age){
        if(age > 0){
            this.age = age;
        }
        else{
            System.out.println("Invalid age.... ");
        }
    }
    //----------Abstract method------------
    abstract String	calculateRole();
    //------------Overriding methods---------
    public String toString(){
        return getClass().getSimpleName() + "[" + " ID = " + id + ", Name = " + name + ", Age = " + age + ", Role = " + calculateRole() + ", University Name = " + UNIVERSITY_NAME;
    }
    public void displayDetails(){
        System.out.println(this.toString());
    }
}


// ------------------CHILD CLASSES---------------------

class Student extends Person{
    //private variables
    private String course;
    private int semester;
    // constructors
    Student(String name, int age , String course){
        this(name , age , course , 1);
    }
    Student(String name, int age, String course, int semester){
        super(name , age);
        this.course = course;
        this.semester = semester;
    }
    // getters
    public String getCourse(){
        return course;
    }
    public int getSemeseter(){
        return semester;
    }
    // setters
    public void setCourse(String course){
        this.course = course;
    }
    public void setSemeseter(int semester){
        if(semester > 0){
            this.semester = semester;
        }
        else{
            System.out.println("Invalid Semester value");
        }
    }
    // implementing abstract methods
    public String calculateRole(){
        return "Student";
    }
    // displaydetails methods 
    public String toString(){
        return super.toString() + ", Course = " + course + ", Semester = " + semester;
    }
    public void displayDetails(){
        System.out.println(toString());
    }
}

class Faculty extends Person implements Payable , Identifiable{
    //private variables
    private String department;
    private double basesalary;
    //constructors
    Faculty(String name, int age , String department , double basesalary){
        super(name , age);
        this.department = department;
        this.basesalary = basesalary;
    }
    //getters
    public String getDepartment(){
        return department;
    }
    public double getBasesalary(){
        return basesalary;
    }
    // setters
    public void setDepartment(String department){
        this.department = department;
    }
    public void setBasesalary(double basesalary){
        this.basesalary = basesalary;
    }
    // implementing inherited abstract methods
    public String calculateRole(){
        return "Faculty";
    }
    public double calculateSalary(){
        return basesalary;
    }
    public double calculateSalary(double bonus){
        return basesalary + bonus;
    }
    public String getId(){
        return super.getId();
    }
    public void generateIdCard() {
        System.out.println("---- FACULTY ID CARD ----");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Department: " + department);
        System.out.println(getUniversityName());
        System.out.println("-------------------------");
    }
    public void displayDetails(){
        System.out.println(this + ", Department = " + department + ", BaseSalary = " + basesalary);
    }
}
class Staff extends Person implements Payable{
    // private variables
    private String role;
    private int hourlyRate;
    private int hoursWorked;
    // constructors 
    Staff(String name , int age, String role, int hourlyRate, int hoursWorked){
        super(name , age);
        this.role = role;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    // getters
    public String getRole(){
        return role;
    }
    public int getHourlyRate(){
        return hourlyRate;
    }
    public int getHoursWorked(){
        return hoursWorked;
    }
    // setters
    public void setRole(String role){
        this.role = role;
    }
    public void setHourlyRate(int hourlyRate){
        if(hourlyRate > 0){
            this.hourlyRate = hourlyRate;
        }
    }
    public void setHoursWorked (int hoursWorked){
        if(hoursWorked > 0){
            this.hoursWorked = hoursWorked;
        }
    }

    // implemented abstract methods
    public double calculateSalary(){
        return hourlyRate * hoursWorked;
    }
    public String calculateRole(){
        return "Staff";
    }
    public double calculateSalary(int extra_hours){
        return hourlyRate * (hoursWorked + extra_hours);
    }

    public void displayDetails(){
        System.out.println(this +", StaffRole = " + role + ", HourlyRate = " + hourlyRate + ", HoursWorked = " + hoursWorked);
    }
}
class Department {

    private String departmentName;

    // ---- Plain fixed-size array instead of ArrayList ----
    private Faculty[] facultyMembers;
    private int facultyCount; // tracks how many slots are actually filled

    static int totalDepartments = 0;

    public Department(String departmentName) {
        this.departmentName = departmentName;
        this.facultyMembers = new Faculty[10]; // supports up to 10 faculty
        this.facultyCount = 0;
        totalDepartments++;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    // ---- Method overloading ----
    public void addFaculty(Faculty f) {
        if (facultyCount < facultyMembers.length) {
            facultyMembers[facultyCount] = f;
            facultyCount++;
            System.out.println(f.getName() + " added to " + departmentName + " department.");
        } else {
            System.out.println("Department is full. Cannot add " + f.getName());
        }
    }

    public void addFaculty(Faculty f, String note) {
        if (facultyCount < facultyMembers.length) {
            facultyMembers[facultyCount] = f;
            facultyCount++;
            System.out.println(f.getName() + " added to " + departmentName +
                                " department. Note: " + note);
        } else {
            System.out.println("Department is full. Cannot add " + f.getName());
        }
    }

    public void listFaculty() {
        System.out.println("Faculty in " + departmentName + ":");
        for (int i = 0; i < facultyCount; i++) {
            System.out.println(" - " + facultyMembers[i].getName());
        }
    }
}