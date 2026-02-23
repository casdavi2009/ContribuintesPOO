package entities;

public class TaxPayer {

	public static final double SALARY_TAX_MORE_THAN_3000 = 10.0;
	public static final double SALARY_TAX_MORE_THAN_5000 = 20.0;
	public static final double SERVICE_TAX = 15.0;
	public static final double CAPITAL_TAX = 20.0;
	public static final double REBATE_LIMIT = 0.3;
	
	private double salaryInCome;
	private double servicesInCome;
	private double capitalInCome;
	private double healthSpending;
	private double educationSpending;
	
	public TaxPayer(double salaryInCome, double servicesInCome, double capitalInCome, double healthSpending, double educationSpending) {
		this.salaryInCome = salaryInCome;
		this.servicesInCome = servicesInCome;
		this.capitalInCome = capitalInCome;
		this.healthSpending = healthSpending;
		this.educationSpending = educationSpending;
	}
	
	
	public double getSalaryInCome() {
		return salaryInCome;
	}

	public double getServicesInCome() {
		return servicesInCome;
	}

	public double getCapitalInCome() {
		return capitalInCome;
	}

	public double getHealthSpending() {
		return healthSpending;
	}

	public double getEducationSpending() {
		return educationSpending;
	}

	public double salaryTax() {
		double calc = 0.0;
		if(salaryInCome < 3000.0) {
			calc = 0.0;
		}else if(salaryInCome < 5000.0) {
			calc = salaryInCome * (SALARY_TAX_MORE_THAN_3000 / 100);
		}else if(salaryInCome >= 5000.0) {
			calc = salaryInCome * (SALARY_TAX_MORE_THAN_5000 / 100);
		}
		return calc;
	}
	
	public double serviceTax() {
		double calc= 0.0;
		if(servicesInCome > 0.0) {
			calc = servicesInCome * (SERVICE_TAX / 100);
		}
		return calc;
	}
	
	public double capitalTax() {
		double calc= 0.0;
		if(capitalInCome > 0.0) {
			calc = capitalInCome * (CAPITAL_TAX / 100);
		}
		return calc;
	}
	
	public double grossTax() {
		double grossTax = (salaryTax() + capitalTax() + serviceTax());
		return grossTax;
	}
	
	public double taxRebate() {
		double rebateLimit = grossTax() * REBATE_LIMIT;
		double totalSpends = healthSpending + educationSpending;
		double taxRebate = 0.0;
		if(rebateLimit > totalSpends) {
			taxRebate = totalSpends;
		}else {
			taxRebate = rebateLimit;
		}
		return taxRebate;
	}
	
	public double netTax() {
		double netTax = grossTax() - taxRebate();
		return netTax;
	}
	
	public String toString() {
		return "Imposto Bruto total: "
				+ String.format("%.2f%n", grossTax())
				+ "Abatimento: "
				+ String.format("%.2f%n", taxRebate())
				+ "Imposto Devido: "
				+ String.format("%.2f%n", netTax());
		
	}
}
