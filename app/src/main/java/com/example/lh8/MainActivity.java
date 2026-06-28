package com.example.lh8;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.AdapterView;
import android.content.DialogInterface;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editTextUsername;
    private EditText editTextHobby;
    private Button buttonSubmit;
    private ListView listViewRecords;

    private List<String> records = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextUsername = findViewById(R.id.editText_username);
        editTextHobby = findViewById(R.id.editText_hobby);
        buttonSubmit = findViewById(R.id.button_submit);
        listViewRecords = findViewById(R.id.listView_records);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, records);
        listViewRecords.setAdapter(adapter);

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editTextUsername.getText().toString();
                String hobby = editTextHobby.getText().toString();

                if (username.isEmpty()) {
                    Toast.makeText(MainActivity.this, "用户名不能为空", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (hobby.isEmpty()) {
                    Toast.makeText(MainActivity.this, "爱好不能为空", Toast.LENGTH_SHORT).show();
                    return;
                }

                String record = "用户名: " + username + ", 爱好: " + hobby;
                records.add(record);
                adapter.notifyDataSetChanged();
                editTextUsername.setText("");
                editTextHobby.setText("");
            }
        });

        listViewRecords.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, final int position, long id) {
                // 创建一个AlertDialog用于确认删除
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("确认删除");
                builder.setMessage("是否删除这条记录？");
                builder.setPositiveButton("是", new AlertDialog.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // 用户点击"是"，删除记录
                        records.remove(position);
                        adapter.notifyDataSetChanged();
                    }
                });
                builder.setNegativeButton("否", null);
                builder.show();
            }
        });
    }
}