package com.zem.capichat.presenter;

import com.zem.capichat.model.Message;
import java.util.ArrayList;
import java.util.List;

public class ChatPresenter implements ChatContract.Presenter {

    private ChatContract.View view;
    private List<Message> messages;

    public ChatPresenter() {
        messages = new ArrayList<>();
        // Tambah pesan default
        messages.add(new Message("1", "system", "user", "Selamat datang di CapiChat!", System.currentTimeMillis()));
    }

    @Override
    public void attachView(ChatContract.View view) {
        this.view = view;
    }

    @Override
    public void sendMessage(String content) {
        if (content == null || content.trim().isEmpty()) {
            return;
        }

        // Add user message
        Message userMessage = new Message(
                String.valueOf(System.currentTimeMillis()),
                "user",
                "system",
                content,
                System.currentTimeMillis()
        );
        messages.add(userMessage);

        if (view != null) {
            view.onMessageSent();
            view.showMessages(messages);
        }

        // Simulate bot reply after 1 second
        simulateBotReply();
    }

    private void simulateBotReply() {
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Message botMessage = new Message(
                        String.valueOf(System.currentTimeMillis()),
                        "system",
                        "user",
                        "Terima kasih pesan Anda sudah diterima!",
                        System.currentTimeMillis()
                );
                messages.add(botMessage);

                if (view != null) {
                    view.showMessages(messages);
                }
            }
        }, 1000);
    }

    @Override
    public void loadMessages() {
        if (view != null) {
            view.showMessages(messages);
        }
    }
}