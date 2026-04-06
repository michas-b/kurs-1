public class EmployeeBook {
    Employee[] employees = new Employee[10];

    /*
    public void setEmployees(Employee employee) {
        if (this.employees.length > 0) {
            this.employees[this.employees.length - 1] = employee;
        } else {
            this.employees[0] = employee;
        }
    }
    */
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
                summSelary += employee.getSalary();
                countEmployee++;
            } else {
                return 0;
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
                            System.out.println(employee.toString() + " Налог: " + (int) (employee.getSalary() * 0.13));
                            break;
                        case "PROGRESSIVE":
                            if (employee.getSalary() < 150) {
                                System.out.println(employee.toString() + " Налог: " + (int) (employee.getSalary() * 0.13));
                            } else if (employee.getSalary() >= 150 && employee.getSalary() < 350) {
                                System.out.println(employee.toString() + " Налог: " + (int) (employee.getSalary() * 0.17));
                            } else {
                                System.out.println(employee.toString() + " Налог: " + (int) (employee.getSalary() * 0.21));
                            }
                            break;
                    }
                } else {
                    break;
                }
        } else {
            System.out.println("Не верно указана схема налогооблажения");
        }
    }

    public void salaryIndexation(int department, double percentSalaryIndex) {
        for (Employee employee : this.employees) {
            if (employee != null) {
                if (employee.getDepartment() == department) {
                    employee.setSalary((int) (employee.getSalary() + ((employee.getSalary() / 100.0) * percentSalaryIndex)));
                } else {
                    continue;
                }
            }
        }

    }

    public void firstLargeSalaryEmployeeDepartment(int department, int salary) {
        for (int i = 0; i < this.employees.length; i++) {
            if (this.employees[i] != null) {
                if (this.employees[i].getDepartment() == department && this.employees[i].getSalary() > salary) {
                    this.employees[i].printShortInfo();
                    break;
                }
            }
        }
    }

    public void firstSmallSalaryEmployeeNumber(int wage, int employeeNumber) {
        int eN = 0;
        while (eN <= employeeNumber) {
            if (eN < this.employees.length) {
                if (this.employees[eN] != null) {
                    if (wage > this.employees[eN].getSalary()) {
                        System.out.println(this.employees[eN].getId());
                        break;
                    }
                }
                eN++;
            }
        }
    }

    public boolean availabilityEmployee(Employee person) {
        for (Employee employee : this.employees) {
            if(employee != null) {
                if (employee.equals(person)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean addEmployeeToBook(Employee person) {
        for (int i = 0; i < this.employees.length; i++) {
            if (this.employees[i] == null) {
                this.employees[i] = person;
                return true;
            }
        }
        return false;
    }

    public Employee getEmployee(int idEmployee) {
        for (Employee employee : this.employees) {
            if (employee != null) {
                if (employee.getId() > 0 && employee.getId() == idEmployee) {
                    return employee;
                }
            }
        }
        return null;
    }
}

