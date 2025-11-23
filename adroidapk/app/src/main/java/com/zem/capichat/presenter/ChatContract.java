package com.zem.capichat.presenter;

import com.zem.capichat.model.Message;
import java.util.List;

public interface ChatContract {

    interface View {
        void showMessages(List<Message> messages);
        void showError(String message);
        void onMessageSent();
    }

    interface Presenter {
        void sendMessage(String message);
        void loadMessages();
        void attachView(View view);
    }
}