
public class Main {
    public static void main(String[] args) {
        EmployeeBook bookPersonal = new EmployeeBook();
        Employee genDir = new Employee("Иванов Иван Иванович", 1, 450);
        System.out.println("bookPersonal.addEmployeeToBook(genDir) = " + bookPersonal.addEmployeeToBook(genDir));
        Employee zamDir = new Employee("Петров Петр Петрович", 1, 400);
        System.out.println("bookPersonal.addEmployeeToBook(zamDir) = " + bookPersonal.addEmployeeToBook(zamDir));
        Employee finDir = new Employee("Васильева Василиса Васильевна", 2, 390);
        System.out.println("bookPersonal.addEmployeeToBook(finDir) = " + bookPersonal.addEmployeeToBook(finDir));
        Employee glavBuh = new Employee("Марьина Мария Макаровна", 2, 350);
        System.out.println("bookPersonal.addEmployeeToBook(glavBuh) = " + bookPersonal.addEmployeeToBook(glavBuh));
        Employee itDir = new Employee("Сидоров Сидор Петрович", 3, 380);
        System.out.println("bookPersonal.addEmployeeToBook(itDir) = " + bookPersonal.addEmployeeToBook(itDir));
        Employee sysAdmin = new Employee("Сеткин Степан Степанович", 3, 160);
        System.out.println("bookPersonal.addEmployeeToBook(sysAdmin) = " + bookPersonal.addEmployeeToBook(sysAdmin));
        Employee hrDir = new Employee("Ненастина Анастасия Анатольевна", 4, 330);
        System.out.println("bookPersonal.addEmployeeToBook(hrDir) = " + bookPersonal.addEmployeeToBook(hrDir));
        Employee recruter = new Employee("Антонова Антонина Антоновна", 4, 100);
        System.out.println("bookPersonal.addEmployeeToBook(recruter) = " + bookPersonal.addEmployeeToBook(recruter));
        Employee dirMarket = new Employee("Захаров Зазар Захарович", 5, 395);
        System.out.println("bookPersonal.addEmployeeToBook(dirMarket) = " + bookPersonal.addEmployeeToBook(dirMarket));
        Employee KAM = new Employee("Камилова Камила Камиловна", 5, 250);
        System.out.println("bookPersonal.addEmployeeToBook(KAM) = " + bookPersonal.addEmployeeToBook(KAM));
        Employee manager = new Employee("Васильев Василий Васильевич", 5, 50);
        System.out.println("bookPersonal.addEmployeeToBook(manager) = " + bookPersonal.addEmployeeToBook(manager));
        System.out.println(" ");
        bookPersonal.getAllEployees();
        System.out.println(" ");
        System.out.println("bookPersonal.averageSalary() = " + bookPersonal.averageSalary());
        System.out.println("Tax PROGRESSIVE");
        bookPersonal.taxEployees("PROGRESSIVE");
        System.out.println("Tax PROPORTIONAL");
        bookPersonal.taxEployees("PROPORTIONAL");
        System.out.println(" ");
        System.out.println("bookPersonal.salaryIndexation(3,10) ");
        bookPersonal.salaryIndexation(3,10.0);
        System.out.println("bookPersonal.getEmployee(5).toString() = " + bookPersonal.getEmployee(5).toString());
        System.out.println("bookPersonal.getEmployee(6).toString() = " + bookPersonal.getEmployee(6).toString());
        System.out.println(" ");
        System.out.println("bookPersonal.firstLargeSalaryEmployeeDepartment(4,200)");
        bookPersonal.firstLargeSalaryEmployeeDepartment(4,200);
        System.out.println(" ");
        System.out.println("bookPersonal.firstSmallSalaryEmployeeNumber(200,8)");
        bookPersonal.firstSmallSalaryEmployeeNumber(200,8);
        System.out.println(" ");
        System.out.println("bookPersonal.availabilityEmployee(manager) = " + bookPersonal.availabilityEmployee(manager));
        System.out.println(" ");
        System.out.println("KAM.getDepartment() = " + KAM.getDepartment());
        KAM.setDepartment(2);
        System.out.println("KAM.getDepartment() = " + KAM.getDepartment());
        System.out.println("glavBuh.getId() = " + glavBuh.getId());
        System.out.println("zamDir.getSalary() = " + zamDir.getSalary());
        System.out.println("zamDir.setSalary(405)");
        zamDir.setSalary(405);
        System.out.println("zamDir.getSalary() = " + zamDir.getSalary());
        itDir.printShortInfo();
        System.out.println("hrDir.toString() = " + hrDir.toString());
        System.out.println("sysAdmin.equalsContract(recruter) = " + sysAdmin.equalsContract(recruter));

    }
}