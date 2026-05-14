package com.skillsoft.inheritance;

public class FrontLoadingManual extends WashingMachine{
    public String state = "stopped";
    public void displayState() {
        System.out.println("public method displayState:() public string state: " + state);
    }
    
}
