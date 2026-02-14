package model;

public class Student {

    private int id;
    private String rollNumber;
    private String name;
    private String email;
    private String password;
    private String department;
    private int year;

    // ===============================
    // Default Constructor
    // ===============================
    public Student() {
    }

    // ===============================
    // Constructor for Login Fetch
    // ===============================
    public Student(int id, String rollNumber, String name,
                   String email, String department, int year) {

        this.id = id;
        this.rollNumber = rollNumber;
        this.name = name;
        this.email = email;
        this.department = department;
        this.year = year;
    }

    // ===============================
    // Constructor for Registration
    // ===============================
    public Student(String rollNumber, String name,
                   String email, String password,
                   String department, int year) {

        this.rollNumber = rollNumber;
        this.name = name;
        this.email = email;
        this.password = password;
        this.department = department;
        this.year = year;
    }

    // ===============================
    // Getters
    // ===============================
    public int getId() {
        return id;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    // ===============================
    // Setters
    // ===============================
    public void setId(int id) {
        this.id = id;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // ===============================
    // toString()
    // ===============================
    @Override
    public String toString() {
        return "Student{" +
                "ID=" + id +
                ", Roll Number='" + rollNumber + '\'' +
                ", Name='" + name + '\'' +
                ", Email='" + email + '\'' +
                ", Department='" + department + '\'' +
                ", Year=" + year +
                '}';
    }
}
