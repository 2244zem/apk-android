package com.zem.capichat;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zem.capichat.model.Message;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BotAIActivity extends AppCompatActivity {

    private RecyclerView recyclerViewAIChat;
    private EditText editTextAIInput;
    private Button buttonAISend, buttonBack;
    private LinearLayout typingIndicator;
    private List<Message> messageList;
    private ChatAdapter chatAdapter;

    private String[] aiResponses = {
            "Sebagai AI, saya bisa membantu Anda dengan banyak hal! 🤖",
            "Itu pertanyaan yang menarik! Mari kita bahas... 💭",
            "Saya bisa memberikan saran kreatif untuk Anda! 🎨",
            "Untuk pertanyaan itu, saya sarankan... 💡",
            "Wow, topik yang mendalam! Mari eksplor lebih lanjut... 🔍",
            "Saya senang Anda bertanya tentang itu! 😊",
            "Berdasarkan pengetahuan saya... 📚",
            "Itu ide yang brilliant! 🌟",
            "Mari kita berpikir out of the box! 🚀",
            "Saya punya beberapa suggestions untuk Anda... 💫"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bot_ai);

        initViews();
        setupRecyclerView();
        setupClickListeners();

        addAIMessage("Halo! Saya CapiAI 🤖\nSaya adalah asisten AI yang siap membantu Anda!\nTanya saya apa saja!");
    }

    private void initViews() {
        recyclerViewAIChat = findViewById(R.id.recyclerViewAIChat);
        editTextAIInput = findViewById(R.id.editTextAIInput);
        buttonAISend = findViewById(R.id.buttonAISend);
        buttonBack = findViewById(R.id.buttonBack);
        typingIndicator = findViewById(R.id.typingIndicator);

        messageList = new ArrayList<>();
    }

    private void setupRecyclerView() {
        chatAdapter = new ChatAdapter(messageList);
        recyclerViewAIChat.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewAIChat.setAdapter(chatAdapter);
    }

    private void setupClickListeners() {
        buttonAISend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendAIMessage();
            }
        });

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void sendAIMessage() {
        String messageText = editTextAIInput.getText().toString().trim();
        if (!messageText.isEmpty()) {
            addUserMessage(messageText);
            editTextAIInput.setText("");

            showTypingIndicator();

            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    hideTypingIndicator();
                    String aiResponse = getRandomAIResponse();
                    addAIMessage(aiResponse);
                }
            }, 2000 + new Random().nextInt(1000));
        }
    }

    private void addUserMessage(String text) {
        Message message = new Message();
        message.setId(String.valueOf(System.currentTimeMillis()));
        message.setSenderId("user");
        message.setContent(text);
        message.setTimestamp(System.currentTimeMillis());

        messageList.add(message);
        chatAdapter.notifyItemInserted(messageList.size() - 1);
        recyclerViewAIChat.scrollToPosition(messageList.size() - 1);
    }

    private void addAIMessage(String text) {
        Message message = new Message();
        message.setId(String.valueOf(System.currentTimeMillis()));
        message.setSenderId("ai");
        message.setContent(text);
        message.setTimestamp(System.currentTimeMillis());

        messageList.add(message);
        chatAdapter.notifyItemInserted(messageList.size() - 1);
        recyclerViewAIChat.scrollToPosition(messageList.size() - 1);
    }

    private void showTypingIndicator() {
        typingIndicator.setVisibility(View.VISIBLE);
    }

    private void hideTypingIndicator() {
        typingIndicator.setVisibility(View.GONE);
    }

    private String getRandomAIResponse() {
        Random random = new Random();
        return aiResponses[random.nextInt(aiResponses.length)];
    }

    private class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ViewHolder> {
        private List<Message> messages;

        public ChatAdapter(List<Message> messages) {
            this.messages = messages;
        }

        @Override
        public int getItemViewType(int position) {
            return messages.get(position).getSenderId().equals("user") ? 0 : 1;
        }

        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            View view;
            if (viewType == 0) {
                view = android.view.LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_message_user, parent, false);
            } else {
                view = android.view.LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_message_bot, parent, false);
            }
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Message message = messages.get(position);
            holder.textMessage.setText(message.getContent());
        }

        @Override
        public int getItemCount() {
            return messages.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            android.widget.TextView textMessage;

            ViewHolder(View itemView) {
                super(itemView);
                textMessage = itemView.findViewById(R.id.textMessage);
            }
        }
    }
}