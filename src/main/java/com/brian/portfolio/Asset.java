package com.brian.portfolio;

public class Asset {
	private final String ticker;
	private final String name;
	private double currentPrice;
	private static String normalizeTicker(String raw) {
		if(raw == null) {
			throw new IllegalArgumentException("No Ticker symbol.");
		}
		String t = raw.trim();
		if(t.isEmpty()) {
			throw new IllegalArgumentException("No Ticker symbol.");
		}
		else if(t.length() > 10) {
			throw new IllegalArgumentException("Invalid length for Ticker symbol.");
		}
		else {
			return t.toUpperCase();
		}
	}
	public Asset(String ticker, String name, double currentPrice) {
		this.ticker = normalizeTicker(ticker);
		if(name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("No name provided.");
		}
		
		this.name = name.trim();
		validatePrice(currentPrice);
		this.currentPrice = currentPrice;
		
	}
	private static void validatePrice(double currentPrice) {
		if(currentPrice <= 0) {
			throw new IllegalArgumentException("Price must be greater than 0 and finite. "+ currentPrice);
		}
		else if(!Double.isFinite(currentPrice)) {
			throw new IllegalArgumentException("Price must be greater than 0 and finite. "+ currentPrice);
		}
	}
	public String getTicker() {
		return ticker;
	}
	
	public String getName() {
		return name;
	}
	
	public double getCurrentPrice() {
		return currentPrice;
	}
	public void setCurrentPrice(double price) {
		validatePrice(price);
		this.currentPrice = price;
	}
	
}
