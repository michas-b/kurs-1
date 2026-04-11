
public class Main {
    public static void main(String[] args) {
        Employee genDir = new Employee("Иванов Иван Иванович", 1, 450);
        Employee zamDir = new Employee("Петров Петр Петрович", 1, 400);
        Employee finDir = new Employee("Васильева Василиса Васильевна", 2, 390);
        Employee glavBuh = new Employee("Марьина Мария Макаровна", 2, 350);
        Employee itDir = new Employee("Сидоров Сидор Петрович", 3, 380);
        Employee sysAdmin = new Employee("Сеткин Степан Степанович", 3, 160);
        Employee hrDir = new Employee("Ненастина Анастасия Анатольевна", 4, 330);
        Employee recruter = new Employee("Антонова Антонина Антоновна", 4, 100);
        Employee dirMarket = new Employee("Захаров Зазар Захарович", 5, 395);
        Employee KAM = new Employee("Камилова Камила Камиловна", 5, 250);
        Employee manager = new Employee("Васильев Василий Васильевич", 5, 50);


        EmployeeBook bookNull = new EmployeeBook();
        bookNull.getAllEployees();
        System.out.println(" ");
        System.out.println("bookNull.averageSalary() = " + bookNull.averageSalary());
        System.out.println("Tax PROGRESSIVE");
        bookNull.taxEployees("PROGRESSIVE");
        System.out.println("Tax PROPORTIONAL");
        bookNull.taxEployees("PROPORTIONAL");
        System.out.println(" ");
        System.out.println("bookNull.salaryIndexation(3,10) ");
        bookNull.salaryIndexation(3,10.0);
        System.out.println(" ");
        System.out.println("bookNull.firstLargeSalaryEmployeeDepartment(4,200)");
        bookNull.firstLargeSalaryEmployeeDepartment(4,200);
        System.out.println(" ");
        System.out.println("bookNull.firstSmallSalaryEmployeeNumber(200,8)");
        bookNull.firstSmallSalaryEmployeeNumber(200,8);
        System.out.println(" ");
        System.out.println("bookNull.availabilityEmployee(manager) = " + bookNull.availabilityEmployee(manager));
        System.out.println(" ");
        System.out.println("bookNull.getEmployee(3) = " + bookNull.getEmployee(3));
        System.out.println("---===---");

        EmployeeBook bookPersonalMid = new EmployeeBook();
        System.out.println("bookPersonalMid.addEmployeeToBook(genDir) = " + bookPersonalMid.addEmployeeToBook(genDir));
        System.out.println("bookPersonalMid.addEmployeeToBook(zamDir) = " + bookPersonalMid.addEmployeeToBook(zamDir));
        System.out.println("bookPersonalMid.addEmployeeToBook(finDir) = " + bookPersonalMid.addEmployeeToBook(finDir));
        System.out.println("bookPersonalMid.addEmployeeToBook(sysAdmin) = " + bookPersonalMid.addEmployeeToBook(sysAdmin));
        System.out.println(" ");
        bookPersonalMid.getAllEployees();
        System.out.println(" ");
        System.out.println("bookPersonalMid.averageSalary() = " + bookPersonalMid.averageSalary());
        System.out.println("Tax PROGRESSIVE");
        bookPersonalMid.taxEployees("PROGRESSIVE");
        System.out.println("Tax PROPORTIONAL");
        bookPersonalMid.taxEployees("PROPORTIONAL");
        System.out.println(" ");
        System.out.println("bookPersonalMid.salaryIndexation(3,10) ");
        bookPersonalMid.salaryIndexation(3,10.0);
        System.out.println(" ");
        System.out.println("bookPersonalMid.firstLargeSalaryEmployeeDepartment(4,200)");
        bookPersonalMid.firstLargeSalaryEmployeeDepartment(4,200);
        System.out.println(" ");
        System.out.println("bookPersonalMid.firstSmallSalaryEmployeeNumber(200,8)");
        bookPersonalMid.firstSmallSalaryEmployeeNumber(200,8);
        System.out.println(" ");
        System.out.println("bookPersonalMid.availabilityEmployee(manager) = " + bookPersonalMid.availabilityEmployee(manager));
        System.out.println(" ");
        System.out.println("bookPersonalMid.getEmployee(3) = " + bookPersonalMid.getEmployee(3));
        System.out.println(" ");

        System.out.println("---===---");
        EmployeeBook bookPersonal = new EmployeeBook();
        System.out.println("bookPersonal.addEmployeeToBook(genDir) = " + bookPersonal.addEmployeeToBook(genDir));
        System.out.println("bookPersonal.addEmployeeToBook(zamDir) = " + bookPersonal.addEmployeeToBook(zamDir));
        System.out.println("bookPersonal.addEmployeeToBook(finDir) = " + bookPersonal.addEmployeeToBook(finDir));
        System.out.println("bookPersonal.addEmployeeToBook(glavBuh) = " + bookPersonal.addEmployeeToBook(glavBuh));
        System.out.println("bookPersonal.addEmployeeToBook(itDir) = " + bookPersonal.addEmployeeToBook(itDir));
        System.out.println("bookPersonal.addEmployeeToBook(sysAdmin) = " + bookPersonal.addEmployeeToBook(sysAdmin));
        System.out.println("bookPersonal.addEmployeeToBook(hrDir) = " + bookPersonal.addEmployeeToBook(hrDir));
        System.out.println("bookPersonal.addEmployeeToBook(recruter) = " + bookPersonal.addEmployeeToBook(recruter));
        System.out.println("bookPersonal.addEmployeeToBook(dirMarket) = " + bookPersonal.addEmployeeToBook(dirMarket));
        System.out.println("bookPersonal.addEmployeeToBook(KAM) = " + bookPersonal.addEmployeeToBook(KAM));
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
        System.out.println(" ");
        System.out.println("bookPersonal.firstLargeSalaryEmployeeDepartment(4,200)");
        bookPersonal.firstLargeSalaryEmployeeDepartment(4,200);
        System.out.println(" ");
        System.out.println("bookPersonal.firstSmallSalaryEmployeeNumber(200,8)");
        bookPersonal.firstSmallSalaryEmployeeNumber(200,8);
        System.out.println(" ");
        System.out.println("bookPersonal.availabilityEmployee(manager) = " + bookPersonal.availabilityEmployee(manager));
        System.out.println(" ");
        System.out.println("bookPersonal.getEmployee(3) = " + bookPersonal.getEmployee(3));
        System.out.println(" ");

    }
}