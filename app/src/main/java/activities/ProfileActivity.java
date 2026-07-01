package activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import database.DatabaseHelper;

public class ProfileActivity extends AppCompatActivity {

    TextView tvName, tvEmail, tvPhone;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);

        databaseHelper = new DatabaseHelper(this);

        String userEmail =
                getIntent().getStringExtra("user_email");

        Cursor cursor =
                databaseHelper.getUserDetails(userEmail);

        if (cursor.moveToFirst()) {

            String name =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("name")
                    );

            String email =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("email")
                    );

            String phone =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("phone")
                    );

            tvName.setText("Name : " + name);
            tvEmail.setText("Email : " + email);
            tvPhone.setText("Phone : " + phone);
        }

        cursor.close();
    }
}