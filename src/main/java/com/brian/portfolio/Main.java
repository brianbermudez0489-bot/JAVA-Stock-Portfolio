package com.brian.portfolio;

/**
 * Entry point for the Stock Portfolio & Trading Simulator.
 * This grows into a command-line app as each part of ROADMAP.md is completed.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Stock Portfolio & Trading Simulator - starting up");
        Asset A1 = null;
        Asset A2 = null;
        try {
        	A1 = new Asset("aapl","Apple Corporation", 125.90);
        	A1.setCurrentPrice(-5);
        	
        }
        catch(IllegalArgumentException e){
        	System.out.println("Caught: "+ e.getMessage());
        }
        System.out.println(A1.getTicker()+" " +A1.getName()+" " +A1.getCurrentPrice());
        	 
        try {
        	A2 = new Asset("ant","Anthropic", 100);
        	double price = 128.96;
        	A2.setCurrentPrice(price);
        	System.out.println("New price set to: "+price);
        }
        catch(IllegalArgumentException e1) {
        	System.out.println("Caught: "+ e1.getMessage());
        }
        System.out.println(A2.getTicker()+" " +A2.getName()+" " +A2.getCurrentPrice());
        try {
        	Asset A3 = new Asset("","NVIDIA Corporation", 129.90);
        	A3.getTicker();
        }
        catch(IllegalArgumentException e2) {
        	System.out.println("Caught: "+ e2.getMessage());
        }
       
        
        
    }
}
