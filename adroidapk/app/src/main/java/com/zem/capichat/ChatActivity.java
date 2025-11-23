package com.zem.capichat;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EditText editMessage;
    private ImageButton btnSend;
    private List<ChatMessage> messageList;
    private ChatAdapter adapter;
    private String chatId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        initViews();
        setupRecyclerView();
        setupClickListeners();

        // Get chat info from intent
        chatId = getIntent().getStringExtra("chat_id");
        String chatName = getIntent().getStringExtra("chat_name");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(chatName);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerViewChat);
        editMessage = findViewById(R.id.editMessage);
        btnSend = findViewById(R.id.btnSend);
    }

    private void setupRecyclerView() {
        messageList = new ArrayList<>();
        adapter = new ChatAdapter(messageList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Load sample messages
        loadSampleMessages();
    }

    private void setupClickListeners() {
        btnSend.setOnClickListener(v -> sendMessage());
    }

    private void sendMessage() {
        String message = editMessage.getText().toString().trim();

        if (TextUtils.isEmpty(message)) {
            Toast.makeText(this, "Please enter a message", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create new message
        ChatMessage newMessage = new ChatMessage(
                message,
                "current_user",
                System.currentTimeMillis(),
                true
        );

        // Add to list and update
        messageList.add(newMessage);
        adapter.notifyItemInserted(messageList.size() - 1);

        // Clear input
        editMessage.setText("");

        // Scroll to bottom
        recyclerView.smoothScrollToPosition(messageList.size() - 1);

        // Simulate reply after 1 second
        simulateReply();
    }

    private void simulateReply() {
        recyclerView.postDelayed(() -> {
            ChatMessage reply = new ChatMessage(
                    "This is an automated reply!",
                    "other_user",
                    System.currentTimeMillis(),
                    false
            );

            messageList.add(reply);
            adapter.notifyItemInserted(messageList.size() - 1);
            recyclerView.smoothScrollToPosition(messageList.size() - 1);
        }, 1000);
    }

    private void loadSampleMessages() {
        messageList.add(new ChatMessage("Hello!", "other_user", System.currentTimeMillis() - 300000, false));
        messageList.add(new ChatMessage("Hi there! How are you?", "current_user", System.currentTimeMillis() - 240000, true));
        messageList.add(new ChatMessage("I'm good, thanks! How about you?", "other_user", System.currentTimeMillis() - 180000, false));

        adapter.notifyDataSetChanged();
        recyclerView.scrollToPosition(messageList.size() - 1);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}