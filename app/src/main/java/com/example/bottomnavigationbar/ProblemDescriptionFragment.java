package com.example.bottomnavigationbar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProblemDescriptionFragment extends Fragment {

    private static final String ARG_KEYWORD = "keyword";
    private String keyword;

    public ProblemDescriptionFragment() {}

    public static ProblemDescriptionFragment newInstance(String keyword) {
        ProblemDescriptionFragment fragment = new ProblemDescriptionFragment();
        Bundle args = new Bundle();
        args.putString(ARG_KEYWORD, keyword);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            keyword = getArguments().getString(ARG_KEYWORD);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_problem_description, container, false);

        TextView descriptionText = view.findViewById(R.id.description_text);
        String keyword = getArguments() != null ? getArguments().getString(ARG_KEYWORD) : "No Service";

        descriptionText.setText("Describe your problem with: " + keyword);

        return view;
    }

    private List<String> getSuggestedProblems(String service) {
        List<String> list = new ArrayList<>();
        switch (service) {
            case "Plumber":
                list.add("Pipe leakage");
                list.add("Tap replacement");
                list.add("New fitting");
                break;
            case "Electrician":
                list.add("Wiring issue");
                list.add("Switch replacement");
                list.add("Fan installation");
                break;
            case "Carpenter":
                list.add("Furniture repair");
                list.add("New shelf fitting");
                break;
            case "AC Service":
                list.add("AC not cooling");
                list.add("Gas refill");
                list.add("AC installation");
                break;
            case "Refrigerator Repair":
                list.add("Not cooling");
                list.add("Compressor issue");
                break;
            default:
                list.add("General issue");
                list.add("Custom request");
                break;
        }
        list.add("Other...");
        return list;
    }
}