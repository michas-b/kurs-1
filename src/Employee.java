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

    public int getDepartment() {
        return this.department;
    }

    public void setDepartment(int dep) {
        this.department = dep;
    }

    public int getSalary() {
        return this.salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public boolean equalsContract(Employee person) {
        if(this == person){
            return true;
        }

        if (person == null || getClass() != person.getClass()) {
            return false;
        }
        return person.getSalary() == this.getSalary();
    }

    @Override
    public String toString() {
        return "Табельный номер: " + this.id + " ФИО: " + this.fullName + " Отдел: " + this.department + " Зарплата: " + this.salary;
    }

    public void printShortInfo() {
        System.out.println("ФИО: " + this.fullName + " Зарплата: " + this.salary);
    }

    public int getId(){
       return this.id;
    }

}
