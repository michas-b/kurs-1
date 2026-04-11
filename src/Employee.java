public class Employee {
    private String fullName;
    private int department;
    private int salary;
    private int id;
    private static int countId = 1;

    public Employee(String fullName, int dep, int slr) {
        this.fullName = fullName;
        this.department = dep;
        this.salary = slr;
        this.id = countId;
        countId += 1;
    }

    public String getFullName(){
        if(this.fullName != null){
            return this.fullName;
        }
        else {
            return null;
        }
    }

    public int getDepartment() {
        if (this.department > 0) {
            return this.department;
        } else {
            return -1;
        }
    }

    public void setDepartment(int dep) {
        this.department = dep;
    }

    public int getSalary() {
        if(this.salary>0) {
            return this.salary;
        } else {
            return -1;
        }
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public boolean equals(Employee person) {
        if (this == person) {
            return true;
        }
        if (person == null || getClass() != person.getClass()) {
            return false;
        }
        return person.getSalary() == this.getSalary();
    }

    @Override
    public String toString() {
        if(this != null) {
            return "Табельный номер: " + this.id + " ФИО: " + this.fullName + " Отдел: " + this.department + " Зарплата: " + this.salary;
        } else {
            return "Табельный номер:  ФИО:  Отдел: Зарплата: ";
        }
    }

    public void printShortInfo() {
        if(this.fullName != null) {
            System.out.println("ФИО: " + this.fullName + " Зарплата: " + this.salary);
        }
    }

    public int getId() {
        if (this.id > 0) {
            return this.id;
        } else {
            return -1;
        }
    }

}
