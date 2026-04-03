public class EmployeeBook {
    Employee[] employees = new Employee[10];

    public void setEmployees(Employee employee) {
        if (this.employees.length > 0) {
            this.employees[this.employees.length - 1] = employee;
        } else {
            this.employees[0] = employee;
        }
    }

    public void getAllEployees() {
        for (Employee employee : this.employees) {
            if (employee != null) {
                System.out.println(employee.toString());
            } else {
                break;
            }
        }
    }

    public int averageSalary() {
        int countEmployee = 0;
        int summSelary = 0;
        for (Employee employee : this.employees) {
            if (employee != null) {
                summSelary += employee.getSelary();
                countEmployee++;
            } else {
                break;
            }
        }
        return summSelary / countEmployee;
    }

    public void taxEployees(String taxScheme) {
        if (taxScheme == "PROPORTIONAL" || taxScheme == "PROGRESSIVE") {
            for (Employee employee : this.employees)
                if (employee != null) {
                    switch (taxScheme) {
                        case "PROPORTIONAL":
                            System.out.println(employee.toString() + " Налог: " + (employee.getSelary() / 100) * 13);
                        case "PROGRESSIVE":
                            if (employee.getSelary() < 150) {
                                System.out.println(employee.toString() + " Налог: " + (employee.getSelary() / 100) * 13);
                            } else if (employee.getSelary() < 150 && employee.getSelary() < 350) {
                                System.out.println(employee.toString() + " Налог: " + (employee.getSelary() / 100) * 17);
                            } else {
                                System.out.println(employee.toString() + " Налог: " + (employee.getSelary() / 100) * 21);
                            }
                    }
                } else {
                    break;
                }
        } else {
            System.out.println("Не верно указана схема налогооблажения");
        }
    }

    public void salaryIndexation(int department, int percentSelaryIndex) {
        for (Employee employee : this.employees) {
            if (employee != null) {
                if (employee.getDepartment() == department) {
                    employee.setSelary(employee.getSelary() + (employee.getSelary() / 100 * percentSelaryIndex));
                } else {
                    continue;
                }
            } else {
                break;
            }
        }

    }

    public void firstEmployeeDepartmentLargeSalary(int department, int selary) {
        for (int i = 0; i < this.employees.length; i++) {
            if (this.employees[i].getDepartment() == department && this.employees[i].getSelary() > selary) {
                this.employees[i].printShortInfo();
                break;
            }
        }
    }



}