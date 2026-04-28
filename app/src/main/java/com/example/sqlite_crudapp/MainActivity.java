package com.example.sqlite_crudapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText editId, editName;
    Button btnInsert, btnView, btnUpdate, btnDelete;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editId = findViewById(R.id.editId);
        editName = findViewById(R.id.editName);

        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        db = new DatabaseHelper(this);

        // INSERT
        btnInsert.setOnClickListener(v -> {
            boolean res = db.insertData(editId.getText().toString(),
                    editName.getText().toString());

            showBox("Insert", res ? "Data Inserted Successfully" : "Insert Failed");
        });

        // VIEW
        btnView.setOnClickListener(v -> {
            Cursor cursor = db.getAllData();

            if (cursor.getCount() == 0) {
                showBox("Error", "No Data Found");
                return;
            }

            StringBuilder buffer = new StringBuilder();
            while (cursor.moveToNext()) {
                buffer.append("ID: ").append(cursor.getString(0)).append("\n");
                buffer.append("Name: ").append(cursor.getString(1)).append("\n\n");
            }

            showBox("Data", buffer.toString());
        });

        // UPDATE
        btnUpdate.setOnClickListener(v -> {
            boolean res = db.updateData(editId.getText().toString(),
                    editName.getText().toString());

            showBox("Update", res ? "Data Updated Successfully" : "Update Failed");
        });

        // DELETE
        btnDelete.setOnClickListener(v -> {
            String id = editId.getText().toString().trim();

            if (id.isEmpty()) {
                showBox("Error", "Enter ID to delete");
                return;
            }

            boolean res = db.deleteData(id);

            showBox("Delete", res ? "Data Deleted Successfully" : "ID Not Found");
        });
    }

    // CENTER SQUARE MESSAGE BOX
    public void showBox(String title, String message) {
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .create();

        dialog.show();
    }
}