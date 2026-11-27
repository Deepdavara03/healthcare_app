package com.example.healthcare.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthcare.R;
import com.example.healthcare.model.LabTestModel;

import java.util.ArrayList;

public class LabTestAdapter extends RecyclerView.Adapter<LabTestAdapter.LabTestViewHolder> {

    private ArrayList<LabTestModel> testList;
    private OnLabTestClickListener listener;

    public interface OnLabTestClickListener {
        void onLabTestClick(LabTestModel test);
    }

    public LabTestAdapter(ArrayList<LabTestModel> testList, OnLabTestClickListener listener) {
        this.testList = testList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LabTestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lab_test, parent, false);
        return new LabTestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LabTestViewHolder holder, int position) {
        LabTestModel test = testList.get(position);
        holder.tvName.setText(test.getName());
        holder.tvDetails.setText(test.getDetails());
        holder.tvPrice.setText("Cost: ₹ " + (int) test.getPrice() + "/-");

        holder.btnDetails.setOnClickListener(v -> {
            if (listener != null) {
                listener.onLabTestClick(test);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onLabTestClick(test);
            }
        });
    }

    @Override
    public int getItemCount() {
        return testList != null ? testList.size() : 0;
    }

    public static class LabTestViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDetails, tvPrice;
        Button btnDetails;

        public LabTestViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvPackageName);
            tvDetails = itemView.findViewById(R.id.tvPackageDetails);
            tvPrice = itemView.findViewById(R.id.tvPackagePrice);
            btnDetails = itemView.findViewById(R.id.btnViewPackage);
        }
    }
}
