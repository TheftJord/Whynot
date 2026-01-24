package com.glasses;

public class GlassesNode {
    
    // variables
    private String brand;
    private String modelNumber; // the model number is a string because they put letters in sometime
    private byte lensesSize;
    private byte bridgeSize;
    private short armLength; // arm length is typically around 140 which is just above a byte
    private String color;
    private byte quantity;
    /* if quantity is equal to -1 that means that the glasses are no one being produced
       if quantity is equal to 0 that means that we are sold out of those particular glasses
       if quantity is equal to 1-128 that means that we have that many of those glasses */

    //--------------------------------------setter-----------------------------------------

    /**
     * This is where you set the brand
     * @param s1
     */
    public void setBrand(String s1){
        this.brand = s1;
    }

    /**
     * This is where you set the model number
     * @param s1
     */
    public void setModelNumber(String s1){
        this.modelNumber = s1;
    }

    /**
     * This is where you set the lenses size
     * @param n1
     */
    public void setLensesSize(byte n1){
        this.lensesSize = n1;
    }

    /**
     * This is where you set the bridge size
     * @param n1
     */
    public void setBridgeSize(byte n1){
        this.bridgeSize = n1;
    }

    /**
     * This is where you set the arm length
     * @param n1
     */
    public void setArmLength(short n1){
        this.armLength = n1;
    }

    /**
     * This is where you set the color
     * @param s1
     */
    public void setColor(String s1){
        this.color = s1;
    }

    /**
     * This is how you set the quantity
     * @param n1
     */
    public void setQuantity(byte n1){
        this.quantity = n1;
    }

    //-------------------------------------getters------------------------------------

    /**
     * This is how you get the brand
     * @return
     */
    public String getBrand(){
        return this.brand;
    }

    /**
     * This is how you get the model number
     * @return
     */
    public String getModelNumber(){
        return this.modelNumber;
    }

    /**
     * This is how you get the lenses size
     * @return
     */
    public byte getLensesSize(){
        return this.lensesSize;
    }

    /**
     * This is how you get the bridge size
     * @return
     */
    public byte getBrigdeSize(){
        return this.bridgeSize;
    }
    
    /**
     * This is how you get the color
     * @return
     */
    public String getColor(){
        return this.color;
    }

    /**
     * This is how you get the quantity
     * @return
     */
    public byte getQuantity(){
        return this.quantity;
    }

    //----------------------------------------MISC---------------------------------------

    public String getKey(){
        return this.brand + ":"  + this.modelNumber;
    }

    /**
     * This allows the user to make a pair of glasses equal to another pair of glasses
     * @param other
     */
    public void compare(GlassesNode other){
        this.brand = other.brand;
        this.modelNumber = other.modelNumber;
        this.lensesSize = other.lensesSize;
        this.bridgeSize = other.bridgeSize;
        this.armLength = other.armLength;
        this.color = other.color;
        this.quantity = other.quantity;
    }

}
