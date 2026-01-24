package com.glasses;

import java.util.HashMap;

public class Inventory {

    // This is the list of our inventory
    HashMap<String, GlassesNode> inventoryList = new HashMap<>();

    //----------------------inventory manipluation--------------------------------------

    protected Boolean addToInventory(GlassesNode o1){

        if(validityCheck(o1)){
            inventoryList.put(o1.getKey(),o1);
            return true;
        }
        else{
            return false;
        }
    }

    protected Boolean addToInventory(String s1, String s2, byte n1, byte n2, short n3, String s3, byte n4){
        // converts the values into a usable node
        GlassesNode temp1 = makeNode(s1, s2, n1, n2, n3, s3, n4);

        if(validityCheck(temp1)){
            inventoryList.put(temp1.getKey(),temp1);
            return true;
        }
        else{
            return false;
        }

    }

    //------------------------------------MISC------------------------------------------

    private boolean validityCheck(GlassesNode o1){
        // this checks that the two parts of the information need to search it up has been added
        return !o1.getBrand().isEmpty() && !o1.getModelNumber().isEmpty();
    }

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
