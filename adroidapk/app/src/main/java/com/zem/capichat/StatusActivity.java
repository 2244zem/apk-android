package com.zem.capichat;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class StatusActivity extends AppCompatActivity {

    private ListView listViewStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_status);

        listViewStatus = findViewById(R.id.listViewStatus);
        setupStatus();
    }

    private void setupStatus() {
        List<String> statusList = new ArrayList<>();
        statusList.add("🟢 Ahmad - Baru saja");
        statusList.add("🟢 Budi - 15 menit yang lalu");
        statusList.add("🟡 Citra - 1 jam yang lalu");
        statusList.add("🔴 Dewi - 2 jam yang lalu");
        statusList.add("🟢 Eko - Hari ini 10:30");
        statusList.add("🔴 Fajar - Kemarin");
        statusList.add("🟢 Gita - Sedang online");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, statusList);
        listViewStatus.setAdapter(adapter);
    }
}