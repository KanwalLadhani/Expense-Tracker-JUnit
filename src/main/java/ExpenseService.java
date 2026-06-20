import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ExpenseService — pure business logic layer.
 * No database, no GUI — just calculations and validation rules,
 * which makes it fully unit-testable with JUnit.
 */
public class ExpenseService {

    // ── Validation ───────────────────────────────────────────────────
    public boolean isValidAmount(double amount) {
        return amount > 0;
    }

    public boolean isValidCategory(String category) {
        return category != null && !category.trim().isEmpty();
    }

    public boolean isValidTransaction(Transaction.Type type, String category, double amount) {
        return type != null && isValidCategory(category) && isValidAmount(amount);
    }

    // ── Totals ───────────────────────────────────────────────────────
    public double calculateTotal(List<Transaction> transactions, Transaction.Type type) {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType() == type) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public double calculateTotalIncome(List<Transaction> transactions) {
        return calculateTotal(transactions, Transaction.Type.INCOME);
    }

    public double calculateTotalExpense(List<Transaction> transactions) {
        return calculateTotal(transactions, Transaction.Type.EXPENSE);
    }

    // ── Balance ──────────────────────────────────────────────────────
    public double calculateBalance(List<Transaction> transactions) {
        return calculateTotalIncome(transactions) - calculateTotalExpense(transactions);
    }

    // ── Category breakdown ───────────────────────────────────────────
    public Map<String, Double> calculateCategoryTotals(List<Transaction> transactions, Transaction.Type type) {
        Map<String, Double> totals = new HashMap<>();
        for (Transaction t : transactions) {
            if (t.getType() == type) {
                totals.merge(t.getCategory(), t.getAmount(), Double::sum);
            }
        }
        return totals;
    }

    // ── Filtering ────────────────────────────────────────────────────
    public List<Transaction> filterByType(List<Transaction> transactions, Transaction.Type type) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getType() == type) {
                result.add(t);
            }
        }
        return result;
    }

    public List<Transaction> filterByCategory(List<Transaction> transactions, String category) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getCategory().equalsIgnoreCase(category)) {
                result.add(t);
            }
        }
        return result;
    }
}