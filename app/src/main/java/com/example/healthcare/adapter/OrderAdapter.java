package com.example.healthcare.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthcare.R;
import com.example.healthcare.model.OrderModel;

import java.util.ArrayList;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private ArrayList<OrderModel> orderList;
    private OnOrderActionListener listener;

    public interface OnOrderActionListener {
        void onCancelOrder(OrderModel order);
    }

    public OrderAdapter(ArrayList<OrderModel> orderList, OnOrderActionListener listener) {
        this.orderList = orderList;
        this.listener = listener;
    }

    public void updateList(ArrayList<OrderModel> newList) {
        this.orderList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        OrderModel order = orderList.get(position);

        holder.tvFullname.setText(order.getFullname());
        holder.tvAddress.setText("Address: " + order.getAddress() + (order.getPincode() > 0 ? " (PIN: " + order.getPincode() + ")" : ""));
        holder.tvDateTime.setText("Scheduled: " + order.getDate() + (order.getTime() != null && !order.getTime().isEmpty() ? " at " + order.getTime() : ""));
        holder.tvType.setText("Category: " + order.getOtype().toUpperCase());
        holder.tvAmount.setText("Total: ₹ " + (int) order.getAmount() + "/-");

        String status = order.getStatus();
        holder.tvStatus.setText(status);

        if ("CANCELLED".equalsIgnoreCase(status)) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_badge_cancelled);
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.btn_red));
            holder.btnCancel.setVisibility(View.GONE);
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_badge_confirmed);
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.btn_green));
            holder.btnCancel.setVisibility(View.VISIBLE);
            holder.btnCancel.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onCancelOrder(order);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return orderList != null ? orderList.size() : 0;
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvFullname, tvAddress, tvDateTime, tvType, tvAmount, tvStatus;
        Button btnCancel;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvFullname = itemView.findViewById(R.id.tvOrderFullname);
            tvAddress = itemView.findViewById(R.id.tvOrderAddress);
            tvDateTime = itemView.findViewById(R.id.tvOrderDateTime);
            tvType = itemView.findViewById(R.id.tvOrderType);
            tvAmount = itemView.findViewById(R.id.tvOrderAmount);
            tvStatus = itemView.findViewById(R.id.tvOrderStatus);
            btnCancel = itemView.findViewById(R.id.btnCancelOrder);
        }
    }
}
