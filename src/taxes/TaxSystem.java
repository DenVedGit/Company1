package taxes;

public class TaxSystem {
    public int calcTaxFor(int debit, int credit) {
        return 0;
    }
}
class UsnIncome extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        return (debit * 6) / 100;
    }
}
class UsnIncomeCredit extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        if (debit - credit < 0) {
        return 0;
        } else {
        return ((debit - credit) * 15 / 100);
        }
    }
}