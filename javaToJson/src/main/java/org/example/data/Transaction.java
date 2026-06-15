package org.example.data;

public class Transaction {
    private String id;
    private String recipient;
    private String sender;
    private String amount;

    @Override
    public String toString() {
        return "Transaction{" +
        "id= ' " + id + '\'' +
         ", sender='" + sender + '\'' +
         ", recipient='" + recipient + '\'' +
         ", amount='" + amount + '\'' +
         '}';
    }

    public String getID() {
        return id;
    }

    public void setId(String ene) {
        this.id = id;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient){
        this.recipient = recipient;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender){
        this.sender = sender;
    }

    public String setAmount(String amount) {
        this.amount = amount;
    }

    public String getAmount() {
        return amount;
    }

}
