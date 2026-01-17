public class Employee {
    String name;
    double salary;
    int workingHours;
    int hireYear;

    public Employee(String name, double salary, int workingHours, int hireYear) {
        this.name = name;
        this.salary = salary;
        this.workingHours = workingHours;
        this.hireYear = hireYear;
    }

    public double tax() {
        if (this.salary < 1000) {
            return 0.0;
        } else {
            return this.salary * 0.03;
        }
    }

    public double bonus() {
        if(workingHours > 40) {
            return (workingHours - 40) * 30;
        }else {
            return 0;
        }

    }

    public double raiseSalary() {
        int workedYear = 2021 - this.hireYear;
        if ( workedYear < 10 ){
            return (this.salary/100) * 5;
        }else if (workedYear > 9 && workedYear < 20){
                return (this.salary/100) * 10;
        }else {
            return (salary/100) * 15;
        }
    }

    double totalSalary() {
        return (salary - tax() + bonus() +  raiseSalary());
    }


    public double getSalaryWithTaxAndBonus() {
        return this.salary - tax() + bonus();
    }

    @Override
    public String toString() {
        return "Adı : " + this.name + "\n" +
                "Maaşı : " + this.salary + "\n" +
                "Çalışma Saati : " + this.workingHours + "\n" +
                "Başlangıç Yılı : " + this.hireYear + "\n" +
                "Vergi : " + tax() + "\n" +
                "Bonus : " + bonus() + "\n" +
                "Maaş Artışı : " + raiseSalary() + "\n" +
                // ARTIK HESAP YOK, METOT ÇAĞRISI VAR:
                "Vergi ve Bonuslar ile birlikte maaş : " + getSalaryWithTaxAndBonus() + "\n" +
                "Toplam Maaş : " + (getSalaryWithTaxAndBonus() + raiseSalary());
    }
}
