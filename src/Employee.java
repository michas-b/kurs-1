public class Employee {
    private String fullName;
    private int department;
    private int selary;
    private int id;
    private static int countId = 1;

    public Employee(String fullName, int dep, int slr) {
        this.fullName = fullName;
        this.department = dep;
        this.selary = slr;
        this.id = countId;
        countId += 1;
    }

    public int getDepartment() {
        return this.department;
    }

    public void setDepartment(int dep) {
        this.department = dep;
    }

    public int getSelary() {
        return this.selary;
    }

    public void setSelary(int selary) {
        this.selary = selary;
    }

    public boolean equalsContract(Employee person) {
        if(this == person){
            return true;
        }

        if (person == null || getClass() != person.getClass()) {
            return false;
        }
        return person.getSelary() == this.getSelary();
    }

    @Override
    public String toString() {
        return "Табельный номер: " + this.id + " ФИО: " + this.fullName + " Отдел: " + this.department + " Зарплата: " + this.selary;
    }

    public void printShortInfo() {
        System.out.println("ФИО: " + this.fullName + " Зарплата: " + this.selary);
    }
}
