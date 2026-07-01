package activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

public class HomeActivity extends AppCompatActivity {

    Button btnViewProducts,
            btnMyBids,
            btnWinners,
            btnProfile,
            btnAbout,
            btnUnsold,
            btnLogout;

    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        userEmail =
                getIntent().getStringExtra("user_email");

        btnViewProducts = findViewById(R.id.btnViewProducts);
        btnMyBids = findViewById(R.id.btnMyBids);
        btnWinners = findViewById(R.id.btnWinners);
        btnProfile = findViewById(R.id.btnProfile);
        btnAbout = findViewById(R.id.btnAbout);
        btnUnsold = findViewById(R.id.btnUnsold);
        btnLogout = findViewById(R.id.btnLogout);

        // View Products
        btnViewProducts.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            ProductActivity.class
                    );

            intent.putExtra(
                    "user_email",
                    userEmail
            );

            startActivity(intent);
        });

        // My Bids
        btnMyBids.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            MyBidsActivity.class
                    );

            startActivity(intent);
        });

        // Winners
        btnWinners.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            WinnerActivity.class
                    );

            startActivity(intent);
        });

        // Profile
        btnProfile.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            ProfileActivity.class
                    );

            intent.putExtra(
                    "user_email",
                    userEmail
            );

            startActivity(intent);
        });

        // About
        btnAbout.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            AboutActivity.class
                    );

            startActivity(intent);
        });
        btnUnsold.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            UnsoldItemsActivity.class
                    );

            startActivity(intent);
        });
        // Logout
        btnLogout.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            LoginActivity.class
                    );

            startActivity(intent);
            finish();
        });
    }
}