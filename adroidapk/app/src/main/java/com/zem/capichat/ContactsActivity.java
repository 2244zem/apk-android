package com.zem.capichat;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class ContactsActivity extends AppCompatActivity {

    private ListView listViewContacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        listViewContacts = findViewById(R.id.listViewContacts);
        setupContacts();
    }

    private void setupContacts() {
        List<String> contacts = new ArrayList<>();
        contacts.add("Ahmad - 08123456789");
        contacts.add("Budi - 08129876543");
        contacts.add("Citra - 08127778899");
        contacts.add("Dewi - 08126665544");
        contacts.add("Eko - 08123334455");
        contacts.add("Fajar - 08124443322");
        contacts.add("Gita - 08125556677");
        contacts.add("Hadi - 08128889900");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, contacts);
        listViewContacts.setAdapter(adapter);
    }
}