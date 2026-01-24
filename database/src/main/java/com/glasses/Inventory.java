package com.glasses;

import java.util.HashMap;

/**
 * @author Frostmeiser aka Ed
 */
public class Inventory {

    // This is the list of our inventory
    HashMap<String, GlassesNode> inventoryList = new HashMap<>();

    //----------------------inventory manipluation--------------------------------------

    /**
     * This is a how you add things to inventoryList
     * it is a boolean so I can show whether or not it was added properly to the user
     * This one addes specifically GlassNodes Directy
     * @param o1
     * @return
     */
    protected Boolean addToInventory(GlassesNode o1){

        // checks to make sure it has all the required information
        if(validityCheck(o1)){ // add the info to inventoryList if it has the info and returns true
            inventoryList.put(o1.getKey(),o1);
            return true;
        }
        else{ // returns false if it doesn't have the information required
            return false;
        }
    }

    /**
     * This is a how you add things to inventoryList
     * it is a boolean so I can show whether or not it was added properly to the user
     * This one addes the values individually
     * @param s1
     * @param s2
     * @param n1
     * @param n2
     * @param n3
     * @param s3
     * @param n4
     * @return
     */
    protected Boolean addToInventory(String s1, String s2, byte n1, byte n2, short n3, String s3, byte n4){
        // converts the values into a usable node
        GlassesNode temp1 = makeNode(s1, s2, n1, n2, n3, s3, n4);

        // checks to make sure that it has all the required information
        if(validityCheck(temp1)){  // adds to the list if it has the info and returns true
            inventoryList.put(temp1.getKey(),temp1);
            return true;
        }
        else{ // returns false if doesn't have info
            return false;
        }

    }

    //------------------------------------MISC------------------------------------------

    /**
     * This checks to see if everything is needed to add it to the inventoryList without causing an
     * issue
     * @param o1
     * @return
     */
    private boolean validityCheck(GlassesNode o1){
        // this checks that the two parts of the information need to search it up has been added
        return !o1.getBrand().isEmpty() && !o1.getModelNumber().isEmpty();
    }

    /**
     * this is used to make a Node
     * This is a method because I have a feeling that I am going to need to use this a lot
     * @param s1
     * @param s2
     * @param n1
     * @param n2
     * @param n3
     * @param s3
     * @param n4
     * @return
     */
    private GlassesNode makeNode(String s1, String s2, byte n1, byte n2, short n3, String s3, byte n4){
        // Return Value
        GlassesNode returnNode = new GlassesNode();

        // Addes the Values to the new Node
        returnNode.setBrand(s1);
        returnNode.setModelNumber(s2);
        returnNode.setLensesSize(n1);
        returnNode.setBridgeSize(n2);
        returnNode.setArmLength(n3);
        returnNode.setColor(s3);
        returnNode.setQuantity(n4);

        // Returns Value
        return returnNode;
    }
}
