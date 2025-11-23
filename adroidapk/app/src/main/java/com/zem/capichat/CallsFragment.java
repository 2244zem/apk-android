package com.zem.capichat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CallsFragment extends Fragment {

    private RecyclerView recyclerViewCalls;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calls, container, false);

        recyclerViewCalls = view.findViewById(R.id.recyclerViewCalls);
        setupCallsList();

        return view;
    }

    private void setupCallsList() {
        List<String> calls = new ArrayList<>();
        calls.add("📞 Ahmad - Hari ini 10:30");
        calls.add("📹 Sarah - Video call - Kemarin");
        calls.add("📞 Budi - 2 hari yang lalu");
        calls.add("📹 Lisa - Video call terlewat - 3 hari yang lalu");
        calls.add("📞 Rudi - 1 minggu yang lalu");

        CallsAdapter adapter = new CallsAdapter(calls);
        recyclerViewCalls.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewCalls.setAdapter(adapter);
    }

    private static class CallsAdapter extends RecyclerView.Adapter<CallsAdapter.ViewHolder> {
        private List<String> callsList;

        public CallsAdapter(List<String> callsList) {
            this.callsList = callsList;
        }

        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            View view = android.view.LayoutInflater.from(parent.getContext())
                    .inflate(android.R.layout.simple_list_item_1, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            holder.textView.setText(callsList.get(position));
        }

        @Override
        public int getItemCount() {
            return callsList.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            android.widget.TextView textView;

            ViewHolder(View itemView) {
                super(itemView);
                textView = itemView.findViewById(android.R.id.text1);
            }
        }
    }
}