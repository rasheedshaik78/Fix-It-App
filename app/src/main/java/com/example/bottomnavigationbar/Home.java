package com.example.bottomnavigationbar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.leinardi.android.speeddial.SpeedDialActionItem;
import com.leinardi.android.speeddial.SpeedDialView;

public class Home extends Fragment {

    private View rootView;
    Button click_ac;
    private SpeedDialView speedDialView;

    public Home() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.fragment_home, container, false);

        setupSpeedDial();
        setupServiceCardClicks();

        return rootView;
    }

    private void setupSpeedDial() {
        speedDialView = rootView.findViewById(R.id.fab_speed_dial);

        speedDialView.addActionItem(
                new SpeedDialActionItem.Builder(R.id.fab_problem_service, R.drawable.ic_warning)
                        .setLabel("Problem with Service?")
                        .create());

        speedDialView.addActionItem(
                new SpeedDialActionItem.Builder(R.id.fab_custom_request, R.drawable.ic_edit)
                        .setLabel("Request Custom Service")
                        .create());

        speedDialView.addActionItem(
                new SpeedDialActionItem.Builder(R.id.fab_track_requests, R.drawable.ic_track)
                        .setLabel("Track My Requests")
                        .create());

        speedDialView.setOnActionSelectedListener(actionItem -> {
            // TODO: Implement actual navigation
            return false;
        });
    }

    private void setupServiceCardClicks() {
        // Appliance services
        setCardClick(R.id.card_ac_service, "AC Service");
        setCardClick(R.id.card_washing_machine, "Washing Machine Repair");
        setCardClick(R.id.card_refrigerator, "Refrigerator Repair");
        setCardClick(R.id.card_water_purifier, "Water Purifier");

        // Home repairs
        setCardClick(R.id.card_plumber, "Plumber");
        setCardClick(R.id.card_electrician, "Electrician");
        setCardClick(R.id.card_carpenter, "Carpenter");
        setCardClick(R.id.card_lock_repair, "Lock Repair");
    }

    private void setCardClick(int cardId, String keyword) {
        View card = rootView.findViewById(cardId);
        if (card != null) {
            card.setOnClickListener(v -> openProblemDescriptionFragment(keyword));
        }
    }

    private void openProblemDescriptionFragment(String keyword) {
        Fragment fragment = ProblemDescriptionFragment.newInstance(keyword);

        FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_space, fragment); // replace with your container ID
        transaction.addToBackStack(null);
        transaction.commit();
    }
    private void openFragment(Fragment fragment) {
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.problem_fragment_layout, fragment); // Use the correct container ID from activity_main.xml
        transaction.addToBackStack(null);
        transaction.commit();
    }
}
