package com.skillsoft.inheritance;

public class FrontLoadingSemiAutomatic extends WashingMachine {
    public String state = "stopped";
    public int timer = 70;
    
    public void displayState() {
        System.out.println("public method displayState:() public string state: " + state);
    }
    
    public void displayTimer() {
        System.out.println("public method displayTimer:() public int timer: " + timer);
    }
    
}
