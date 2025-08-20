package com.example.harry_db;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText F_name;
    EditText L_name;
    EditText email;
    EditText Mob_Num;
    EditText subject;
    EditText message;
    RatingBar ratingbar;
    Button btnSave;
    SubmitRequest submitrequest;
    int intMob_Num;
    DB_AccessMod databaseAccessModifier;
    SubmitRequestAdapter adapter;
    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        F_name = findViewById(R.id.F_name);
        L_name = findViewById(R.id.L_name);
        email = findViewById(R.id.email);
        Mob_Num = findViewById(R.id.Mob_Num);
        subject = findViewById(R.id.subject);
        message = findViewById(R.id.message);
        ratingbar = findViewById(R.id.ratingBar);
        btnSave = findViewById(R.id.btnSave);
        listView = findViewById(R.id.listView);

        databaseAccessModifier = new DB_AccessMod(this);

        adapter = new SubmitRequestAdapter(
                MainActivity.this,
                databaseAccessModifier.getResultList(),
                databaseAccessModifier);

        listView.setAdapter(adapter);

        btnSave.setOnClickListener(view -> {
            String mobNumStr = Mob_Num.getText().toString().trim();

            if (F_name.getText().toString().trim().isEmpty() ||
                    L_name.getText().toString().trim().isEmpty() ||
                    email.getText().toString().trim().isEmpty() ||
                    mobNumStr.isEmpty() ||
                    subject.getText().toString().trim().isEmpty() ||
                    message.getText().toString().trim().isEmpty()) {

                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int intMob_Num = Integer.parseInt(mobNumStr);

                submitrequest = new SubmitRequest(
                        -1,
                        F_name.getText().toString(),
                        L_name.getText().toString(),
                        email.getText().toString(),
                        intMob_Num,
                        subject.getText().toString(),
                        message.getText().toString(),
                        ratingbar.getRating());

                boolean success = databaseAccessModifier.addOne(submitrequest);

                Toast.makeText(MainActivity.this,
                        "Success: " + success, Toast.LENGTH_SHORT).show();

                adapter.clear();
                adapter.addAll(databaseAccessModifier.getResultList());
                adapter.notifyDataSetChanged();

                F_name.setText("");
                L_name.setText("");
                email.setText("");
                Mob_Num.setText("");
                subject.setText("");
                message.setText("");
                ratingbar.setRating(0);

            } catch (NumberFormatException ex) {
                Toast.makeText(this, "Invalid Mobile Number", Toast.LENGTH_SHORT).show();
            }
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        adapter.clear();
        adapter.addAll(databaseAccessModifier.getResultList());
        adapter.notifyDataSetChanged();
    }


}
