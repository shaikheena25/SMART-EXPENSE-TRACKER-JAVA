import java.util.ArrayList;

public class ExpenseTracker {

    private ArrayList<Expense> expenses = new ArrayList<>();
    private double budget = 0;

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public void deleteExpense(int index) {
        if (index >= 0 && index < expenses.size()) {
            expenses.remove(index);
        }
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    public double getTotalExpenses() {
        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getBudget() {
        return budget;
    }

    public double getRemainingBudget() {
        return budget - getTotalExpenses();
    }
}