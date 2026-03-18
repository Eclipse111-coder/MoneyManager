//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.example.todolist.piechrtpractise;

public class transaction {
    private String category;
    private Float amount;
    private String TYPE;

    public String toString() {
        return this.TYPE + ": " + this.amount + "₽ (" + this.category + ")";
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    public void setTYPE(String TYPE) {
        this.TYPE = TYPE;
    }

    public String getTYPE() {
        return this.TYPE;
    }

    public Float getAmount() {
        return this.amount;
    }

    public String getCategory() {
        return this.category;
    }
}
