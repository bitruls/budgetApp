package no.truls.budget.model;

import java.time.LocalDate;

public class Transaction {
    private final LocalDate date;
    private final long amountInCents;
    private final TransactionType type;
    private final Category category;
    private final String description;

    public Transaction (LocalDate date,
                        long amountInCents,
                        TransactionType type,
                        Category category,
                        String description) {
        this.date = date;
        this.amountInCents = amountInCents;
        this.type = type;
        this.category = category;
        this.description = description;
    }

    public LocalDate getDate() { return date; }
    public long getAmountInCents() { return amountInCents; }
    public TransactionType getType() {return type; }
    public Category getCategory() { return category; }
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return date + "|" + amountInCents + "|" + type + "|" + category + "|" +description;
    }
}
