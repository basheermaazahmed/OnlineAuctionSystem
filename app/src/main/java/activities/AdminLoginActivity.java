package activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

public class AdminLoginActivity extends AppCompatActivity {

    EditText etAdminUsername, etAdminPassword;
    Button btnAdminLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_login);

        etAdminUsername = findViewById(R.id.etAdminUsername);
        etAdminPassword = findViewById(R.id.etAdminPassword);
        btnAdminLogin = findViewById(R.id.btnAdminLogin);

        btnAdminLogin.setOnClickListener(v -> {

            String username = etAdminUsername.getText().toString().trim();
            String password = etAdminPassword.getText().toString().trim();

            if (username.equals("admin") && password.equals("admin123")) {

                Toast.makeText(
                        AdminLoginActivity.this,
                        "Admin Login Successful",
                        Toast.LENGTH_SHORT
                ).show();

                startActivity(
                        new Intent(
                                AdminLoginActivity.this,
                                AdminDashboardActivity.class
                        )
                );

            } else {

                Toast.makeText(
                        AdminLoginActivity.this,
                        "Invalid Admin Credentials",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}