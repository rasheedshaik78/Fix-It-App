package com.example.bottomnavigationbar;

import android.os.Bundle;
import android.widget.TextView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class My_Orders extends Fragment {

    private RecyclerView recyclerView;
    private TextView noOrdersText;
    private OrdersAdapter adapter;
    private List<OrderModel> orderList;

    public My_Orders() {
        // Required empty public constructor
    }

    public static My_Orders newInstance(String param1, String param2) {
        My_Orders fragment = new My_Orders();
        Bundle args = new Bundle();
        args.putString("param1", param1);
        args.putString("param2", param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my__orders, container, false);

        recyclerView = view.findViewById(R.id.orders_recycler_view);
        noOrdersText = view.findViewById(R.id.no_orders_text);
        orderList = new ArrayList<>();

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new OrdersAdapter(orderList);
        recyclerView.setAdapter(adapter);

        loadUserOrders();

        return view;
    }

    private void loadUserOrders() {
        String email = FirebaseAuth.getInstance().getCurrentUser().getEmail();
        if (email == null) return;

        // Firebase keys cannot contain '.', so replace with ','
        String encodedEmail = email.replace(".", ",");


        FirebaseDatabase.getInstance().getReference("users")
                .child(encodedEmail)
                .child("orders")
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        orderList.clear();

                        if (snapshot.exists()) {
                            for (DataSnapshot orderSnap : snapshot.getChildren()) {
                                OrderModel order = orderSnap.getValue(OrderModel.class);
                                if (order != null) {
                                    orderList.add(order);
                                }
                            }

                            if (orderList.isEmpty()) {
                                showNoOrders();
                            } else {
                                showOrders();
                            }
                        } else {
                            showNoOrders();
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        showNoOrders();  // You can handle errors separately
                    }
                });
    }

    private void showNoOrders() {
        recyclerView.setVisibility(View.GONE);
        noOrdersText.setVisibility(View.VISIBLE);
    }

    private void showOrders() {
        noOrdersText.setVisibility(View.GONE);
        recyclerView.setVisibility(View.VISIBLE);
        adapter.notifyDataSetChanged();
    }
}
