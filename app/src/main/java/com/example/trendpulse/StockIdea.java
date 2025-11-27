package com.example.trendpulse;

public class StockIdea {
    private String symbol;
    private String company;
    private String sector;
    private String risk;
    private double sentimentScore;
    private String sentimentLabel;
    private String idea;

    public StockIdea(String symbol, String company, String sector, String risk,
                     double sentimentScore, String sentimentLabel, String idea) {
        this.symbol = symbol;
        this.company = company;
        this.sector = sector;
        this.risk = risk;
        this.sentimentScore = sentimentScore;
        this.sentimentLabel = sentimentLabel;
        this.idea = idea;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompany() {
        return company;
    }

    public String getSector() {
        return sector;
    }

    public String getRisk() {
        return risk;
    }

    public double getSentimentScore() {
        return sentimentScore;
    }

    public String getSentimentLabel() {
        return sentimentLabel;
    }

    public String getIdea() {
        return idea;
    }
}
