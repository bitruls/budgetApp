package no.truls.budget.service;

import no.truls.budget.model.Transaction;
import no.truls.budget.repo.TransactionRepo;

import java.util.List;

public class TransactionService {
    private final TransactionRepo rep;

    public TransactionService(TransactionRepo rep) {
        this.rep = rep;
    }

    public void add(Transaction tx) {


        //TODO: valider:
        // - amount >0
        // date != null
        // category != null
        rep.save(tx);
    }

    public List<Transaction> listAll() {
        return rep.findAll();
    }
}
