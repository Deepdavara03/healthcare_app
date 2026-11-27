package com.example.healthcare.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthcare.R;
import com.example.healthcare.model.DoctorModel;

import java.util.ArrayList;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {

    private ArrayList<DoctorModel> doctorList;
    private OnDoctorClickListener listener;

    public interface OnDoctorClickListener {
        void onDoctorClick(DoctorModel doctor);
    }

    public DoctorAdapter(ArrayList<DoctorModel> doctorList, OnDoctorClickListener listener) {
        this.doctorList = doctorList;
        this.listener = listener;
    }

    public void updateList(ArrayList<DoctorModel> newList) {
        this.doctorList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_doctor, parent, false);
        return new DoctorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        DoctorModel doctor = doctorList.get(position);
        holder.tvName.setText(doctor.getName());
        holder.tvAddress.setText(doctor.getAddress());
        holder.tvExp.setText(doctor.getExperience());
        holder.tvMobile.setText(doctor.getMobile());
        holder.tvFees.setText("Fees: ₹ " + doctor.getFees() + "/-");

        holder.btnBook.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDoctorClick(doctor);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDoctorClick(doctor);
            }
        });
    }

    @Override
    public int getItemCount() {
        return doctorList != null ? doctorList.size() : 0;
    }

    public static class DoctorViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvAddress, tvExp, tvMobile, tvFees;
        Button btnBook;

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvDoctorName);
            tvAddress = itemView.findViewById(R.id.tvDoctorAddress);
            tvExp = itemView.findViewById(R.id.tvDoctorExp);
            tvMobile = itemView.findViewById(R.id.tvDoctorMobile);
            tvFees = itemView.findViewById(R.id.tvDoctorFees);
            btnBook = itemView.findViewById(R.id.btnBookAppointment);
        }
    }
}
