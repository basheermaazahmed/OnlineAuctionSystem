package activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etPassword, etConfirmPassword;
    Button btnRegister;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);

        databaseHelper = new DatabaseHelper(this);

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()
                    || password.isEmpty() || confirmPassword.isEmpty()) {

                Toast.makeText(RegisterActivity.this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (!password.equals(confirmPassword)) {

                Toast.makeText(RegisterActivity.this,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean result = databaseHelper.insertUser(
                        name, email, phone, password);

                if (result) {

                    Toast.makeText(RegisterActivity.this,
                            "Registration Successful",
                            Toast.LENGTH_SHORT).show();

                    etName.setText("");
                    etEmail.setText("");
                    etPhone.setText("");
                    etPassword.setText("");
                    etConfirmPassword.setText("");

                } else {

                    Toast.makeText(RegisterActivity.this,
                            "Registration Failed",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}