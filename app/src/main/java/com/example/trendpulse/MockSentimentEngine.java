package com.example.trendpulse;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MockSentimentEngine {

    // Static universe of few stocks (demo)
    private static final List<StockIdea> UNIVERSE = new ArrayList<>();

    static {
        // IT
        UNIVERSE.add(new StockIdea("INFY", "Infosys", "IT", "Medium",
                0.82, "Bullish",
                "Strong deal wins and stable margins; suitable for SIP over 2–3 years."));
        UNIVERSE.add(new StockIdea("TCS", "TCS", "IT", "Low",
                0.75, "Positive",
                "Defensive large-cap IT, good for conservative investors seeking stability."));

        // Banking
        UNIVERSE.add(new StockIdea("HDFCBANK", "HDFC Bank", "Banking", "Low",
                0.7, "Positive",
                "Consistent asset quality and strong retail franchise; good core holding."));
        UNIVERSE.add(new StockIdea("ICICIBANK", "ICICI Bank", "Banking", "Medium",
                0.65, "Positive",
                "Improving RoA/RoE, better valuation vs peers; suits moderate risk takers."));

        // Energy
        UNIVERSE.add(new StockIdea("RELIANCE", "Reliance Industries", "Energy", "Medium",
                0.6, "Slightly Positive",
                "Diversified business (retail, telecom, energy); good for long-term compounding."));
        UNIVERSE.add(new StockIdea("ONGC", "ONGC", "Energy", "High",
                -0.15, "Cautious",
                "Cyclical PSU bet; only for high risk investors tracking crude cycles."));
    }

    /**
     * Simple filter+scoring based on user keyword & risk.
     */
    public static List<StockIdea> getIdeas(String keyword, String risk) {
        String key = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        String riskLower = risk.toLowerCase(Locale.ROOT);

        List<StockIdea> result = new ArrayList<>();

        for (StockIdea s : UNIVERSE) {
            boolean matchSector = key.isEmpty()
                    || s.getSector().toLowerCase(Locale.ROOT).contains(key)
                    || s.getCompany().toLowerCase(Locale.ROOT).contains(key)
                    || s.getSymbol().toLowerCase(Locale.ROOT).contains(key);

            boolean matchRisk = riskLower.equals("any")
                    || s.getRisk().toLowerCase(Locale.ROOT).equals(riskLower);

            if (matchSector && matchRisk) {
                result.add(s);
            }
        }

        // If nothing matches, just return highest sentiment ideas as generic options
        if (result.isEmpty()) {
            for (StockIdea s : UNIVERSE) {
                if (s.getSentimentScore() > 0.7) {
                    result.add(s);
                }
            }
        }

        return result;
    }
}
