package com.glasses;

import java.util.LinkedList;

public class Inventory {

    // This is the list of our inventory
    LinkedList<GlassesNode> inventoryList = new LinkedList<>();

    //----------------------inventory manipluation--------------------------------------

    protected void addToInventory(GlassesNode o1){

        if(validityCheck(o1)){
            inventoryList.add(o1);
        }
        else{
            // enter how it will display that it was unable to add to the inventory
        }
    }

    protected void addToInventory(String s1, String s2, byte n1, byte n2, short n3, String s3, byte n4){

    }

    //------------------------------------MISC------------------------------------------

    protected boolean validityCheck(GlassesNode o1){
        // this checks that the two parts of the information need to search it up has been added
        return !o1.getBrand().isEmpty() && !o1.getModelNumber().isEmpty();
    }
}
