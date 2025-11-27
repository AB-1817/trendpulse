package com.example.trendpulse;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StockIdeaAdapter extends RecyclerView.Adapter<StockIdeaAdapter.IdeaViewHolder> {

    private List<StockIdea> ideas;

    public StockIdeaAdapter(List<StockIdea> ideas) {
        this.ideas = ideas;
    }

    public void setIdeas(List<StockIdea> newIdeas) {
        this.ideas = newIdeas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public IdeaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_stock_idea, parent, false);
        return new IdeaViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull IdeaViewHolder holder, int position) {
        StockIdea idea = ideas.get(position);

        holder.tvSymbol.setText(idea.getSymbol());
        String meta = idea.getCompany() + " · Sector: " +
                idea.getSector() + " · Risk: " + idea.getRisk();
        holder.tvMeta.setText(meta);

        String sent = "Sentiment: " + String.format("%.2f", idea.getSentimentScore())
                + " (" + idea.getSentimentLabel() + ")";
        holder.tvSentiment.setText(sent);

        holder.tvIdea.setText(idea.getIdea());
    }

    @Override
    public int getItemCount() {
        return ideas == null ? 0 : ideas.size();
    }

    static class IdeaViewHolder extends RecyclerView.ViewHolder {
        TextView tvSymbol, tvMeta, tvSentiment, tvIdea;

        IdeaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSymbol = itemView.findViewById(R.id.tvSymbol);
            tvMeta = itemView.findViewById(R.id.tvMeta);
            tvSentiment = itemView.findViewById(R.id.tvSentiment);
            tvIdea = itemView.findViewById(R.id.tvIdea);
        }
    }
}
