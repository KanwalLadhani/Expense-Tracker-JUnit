import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class ExpenseServiceTest {

    @Test
    void testValidAmount_PositiveNumber_ReturnsTrue() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidAmount(100.0);
        assertTrue(result);
    }

    @Test
    void testValidAmount_NegativeNumber_ReturnsFalse() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidAmount(-50.0);
        assertFalse(result);
    }

    @Test
    void testValidAmount_Zero_ReturnsFalse() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidAmount(0);
        assertFalse(result);
    }

    @Test
    void testValidCategory_EmptyString_ReturnsFalse() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidCategory("");
        assertFalse(result);
    }

    @Test
    void testValidCategory_Null_ReturnsFalse() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidCategory(null);
        assertFalse(result);
    }

    @Test
    void testValidCategory_ValidString_ReturnsTrue() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidCategory("Food");
        assertTrue(result);
    }

    @Test
    void testCalculateTotalIncome_MultipleTransactions_ReturnsCorrectSum() {
        ExpenseService service = new ExpenseService();
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(1, Transaction.Type.INCOME, "Salary", "Job", 50000.0, LocalDate.now()));
        transactions.add(new Transaction(2, Transaction.Type.INCOME, "Freelance", "Project", 25000.0, LocalDate.now()));
        transactions.add(new Transaction(3, Transaction.Type.EXPENSE, "Food", "Groceries", 5000.0, LocalDate.now()));

        double result = service.calculateTotalIncome(transactions);
        assertEquals(75000.0, result);
    }

    @Test
    void testCalculateTotalExpense_MultipleTransactions_ReturnsCorrectSum() {
        ExpenseService service = new ExpenseService();
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(1, Transaction.Type.EXPENSE, "Food", "Groceries", 5000.0, LocalDate.now()));
        transactions.add(new Transaction(2, Transaction.Type.EXPENSE, "Transport", "Fuel", 3000.0, LocalDate.now()));
        transactions.add(new Transaction(3, Transaction.Type.INCOME, "Salary", "Job", 50000.0, LocalDate.now()));

        double result = service.calculateTotalExpense(transactions);
        assertEquals(8000.0, result);
    }

    @Test
    void testCalculateBalance_IncomeAndExpense_ReturnsCorrectDifference() {
        ExpenseService service = new ExpenseService();
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(1, Transaction.Type.INCOME, "Salary", "Job", 50000.0, LocalDate.now()));
        transactions.add(new Transaction(2, Transaction.Type.EXPENSE, "Food", "Groceries", 5000.0, LocalDate.now()));

        double result = service.calculateBalance(transactions);
        assertEquals(45000.0, result);
    }

    @Test
    void testCalculateTotal_EmptyList_ReturnsZero() {
        ExpenseService service = new ExpenseService();
        List<Transaction> transactions = new ArrayList<>();

        double result = service.calculateTotal(transactions, Transaction.Type.INCOME);
        assertEquals(0.0, result);
    }

    @Test
    void testIsValidTransaction_AllValid_ReturnsTrue() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidTransaction(Transaction.Type.EXPENSE, "Food", 500.0);
        assertTrue(result);
    }

    @Test
    void testIsValidTransaction_NullType_ReturnsFalse() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidTransaction(null, "Food", 500.0);
        assertFalse(result);
    }

    @Test
    void testIsValidTransaction_InvalidAmount_ReturnsFalse() {
        ExpenseService service = new ExpenseService();
        boolean result = service.isValidTransaction(Transaction.Type.EXPENSE, "Food", -100.0);
        assertFalse(result);
    }

    @Test
    void testFilterByType_MixedTransactions_ReturnsOnlyExpenses() {
        ExpenseService service = new ExpenseService();
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(1, Transaction.Type.EXPENSE, "Food", "Groceries", 5000.0, LocalDate.now()));
        transactions.add(new Transaction(2, Transaction.Type.INCOME, "Salary", "Job", 50000.0, LocalDate.now()));
        transactions.add(new Transaction(3, Transaction.Type.EXPENSE, "Transport", "Fuel", 3000.0, LocalDate.now()));

        List<Transaction> result = service.filterByType(transactions, Transaction.Type.EXPENSE);

        assertEquals(2, result.size());
    }

    @Test
    void testFilterByCategory_MatchingCategory_ReturnsCorrectTransactions() {
        ExpenseService service = new ExpenseService();
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(1, Transaction.Type.EXPENSE, "Food", "Groceries", 5000.0, LocalDate.now()));
        transactions.add(new Transaction(2, Transaction.Type.EXPENSE, "Transport", "Fuel", 3000.0, LocalDate.now()));
        transactions.add(new Transaction(3, Transaction.Type.EXPENSE, "Food", "Restaurant", 1500.0, LocalDate.now()));

        List<Transaction> result = service.filterByCategory(transactions, "Food");

        assertEquals(2, result.size());
    }

    @Test
    void testCalculateCategoryTotals_MultipleCategories_ReturnsCorrectMap() {
        ExpenseService service = new ExpenseService();
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(1, Transaction.Type.EXPENSE, "Food", "Groceries", 5000.0, LocalDate.now()));
        transactions.add(new Transaction(2, Transaction.Type.EXPENSE, "Food", "Restaurant", 1500.0, LocalDate.now()));
        transactions.add(new Transaction(3, Transaction.Type.EXPENSE, "Transport", "Fuel", 3000.0, LocalDate.now()));

        Map<String, Double> result = service.calculateCategoryTotals(transactions, Transaction.Type.EXPENSE);

        assertEquals(6500.0, result.get("Food"));
        assertEquals(3000.0, result.get("Transport"));
    }
}