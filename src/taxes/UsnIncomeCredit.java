package taxes;

public class UsnIncomeCredit extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        if (debit - credit < 0) {
            return 0;
        } else {
            return ((debit - credit) * 15 / 100);
        }
    }
}

