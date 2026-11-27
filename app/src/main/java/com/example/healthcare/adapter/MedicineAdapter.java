package com.example.healthcare.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthcare.R;
import com.example.healthcare.model.MedicineModel;

import java.util.ArrayList;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder> implements Filterable {

    private ArrayList<MedicineModel> originalList;
    private ArrayList<MedicineModel> filteredList;
    private OnMedicineClickListener listener;

    public interface OnMedicineClickListener {
        void onMedicineClick(MedicineModel medicine);
    }

    public MedicineAdapter(ArrayList<MedicineModel> list, OnMedicineClickListener listener) {
        this.originalList = list;
        this.filteredList = new ArrayList<>(list);
        this.listener = listener;
    }

    @NonNull
    @Override
    public MedicineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_medicine, parent, false);
        return new MedicineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicineViewHolder holder, int position) {
        MedicineModel med = filteredList.get(position);
        holder.tvName.setText(med.getName());
        holder.tvDetails.setText(med.getDetails());
        holder.tvPrice.setText("Price: ₹ " + (int) med.getPrice() + "/-");

        holder.btnView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMedicineClick(med);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMedicineClick(med);
            }
        });
    }

    @Override
    public int getItemCount() {
        return filteredList != null ? filteredList.size() : 0;
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                String query = constraint == null ? "" : constraint.toString().toLowerCase().trim();
                ArrayList<MedicineModel> resultList = new ArrayList<>();

                if (query.isEmpty()) {
                    resultList.addAll(originalList);
                } else {
                    for (MedicineModel item : originalList) {
                        if (item.getName().toLowerCase().contains(query) || item.getDetails().toLowerCase().contains(query)) {
                            resultList.add(item);
                        }
                    }
                }

                FilterResults filterResults = new FilterResults();
                filterResults.values = resultList;
                return filterResults;
            }

            @SuppressWarnings("unchecked")
            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                filteredList.clear();
                if (results.values != null) {
                    filteredList.addAll((ArrayList<MedicineModel>) results.values);
                }
                notifyDataSetChanged();
            }
        };
    }

    public static class MedicineViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDetails, tvPrice;
        Button btnView;

        public MedicineViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvMedicineName);
            tvDetails = itemView.findViewById(R.id.tvMedicineDetails);
            tvPrice = itemView.findViewById(R.id.tvMedicinePrice);
            btnView = itemView.findViewById(R.id.btnViewMedicine);
        }
    }
}
