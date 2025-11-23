package com.driver;

public class Pizza  {

    private int price;
    private Boolean isVeg;
    private String bill;
    private int cheeseAmount = 80;
    private int toppingAmount = 70;
    private int paperBagAmount = 20;

    public Pizza(Boolean isVeg){
        this.isVeg = isVeg;
        if(isVeg){
            // base price will be 300
            this.price = 300;

        }
        else {
            // price for non-vej: 400
            this.price = 400;
            this.toppingAmount =120;
        }
        this.bill = "Base Price Of The Pizza: " + this.price + "\n";
    }


    public void addExtraCheese(){
        this.price += this.cheeseAmount;
        this.bill += "Extra Cheese Added: " + this.cheeseAmount + "\n";
    }

    public void addExtraToppings(){
        this.price += this.toppingAmount;
        this.bill += "Extra Toppings Added: " + this.toppingAmount + "\n";
    }

    public void addTakeaway(){
        this.price += this.paperBagAmount;
        this.bill += "Paper Bag Added: " + this.paperBagAmount + "\n";
    }

    public String getBill(){
       this.bill += "Total Price Of The Pizza: " + this.price;
        return this.bill;
    }
}
