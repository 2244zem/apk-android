package com.zem.capichat;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public class ChatsFragment extends Fragment {

    private RecyclerView recyclerView;
    private List<Chat> chatList;
    private ChatListAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chats, container, false);

        initViews(view);
        setupRecyclerView();
        loadChats();

        return view;
    }

    private void initViews(View view) {
        recyclerView = view.findViewById(R.id.recyclerView);
    }

    private void setupRecyclerView() {
        chatList = new ArrayList<>();
        adapter = new ChatListAdapter(chatList, this::onChatClick);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
    }

    private void onChatClick(Chat chat) {
        Intent intent = new Intent(getActivity(), ChatActivity.class);
        intent.putExtra("chat_id", chat.getId());
        intent.putExtra("chat_name", chat.getName());
        startActivity(intent);
    }

    private void loadChats() {
        // Data dummy yang lebih real
        chatList.clear();
        chatList.add(new Chat("1", "John Doe", "Hey, how are you?", "10:30 AM", ""));
        chatList.add(new Chat("2", "Jane Smith", "Meeting at 3 PM tomorrow", "09:15 AM", ""));
        chatList.add(new Chat("3", "Mike Johnson", "Sent you a photo", "Yesterday", ""));
        chatList.add(new Chat("4", "Sarah Wilson", "Thanks for your help!", "Yesterday", ""));
        chatList.add(new Chat("5", "Alex Brown", "Call me when you're free", "12/15/23", ""));

        adapter.notifyDataSetChanged();
    }
}