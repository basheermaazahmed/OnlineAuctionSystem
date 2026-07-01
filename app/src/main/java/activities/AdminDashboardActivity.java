package activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

public class AdminDashboardActivity extends AppCompatActivity {

    Button btnAddProduct, btnViewProducts, btnViewBids, btnDeclareWinner, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_dashboard);

        btnAddProduct = findViewById(R.id.btnAddProduct);
        btnViewProducts = findViewById(R.id.btnViewProducts);
        btnViewBids = findViewById(R.id.btnViewBids);
        btnDeclareWinner = findViewById(R.id.btnDeclareWinner);
        btnLogout = findViewById(R.id.btnLogout);

        btnAddProduct.setOnClickListener(v -> {
            Intent intent =
                    new Intent(
                            AdminDashboardActivity.this,
                            AddProductActivity.class
                    );
            startActivity(intent);
        });

        btnViewProducts.setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, ProductActivity.class)));

        btnViewBids.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            AdminDashboardActivity.this,
                            ViewAllBidsActivity.class
                    );

            startActivity(intent);

        });

        btnDeclareWinner.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            AdminDashboardActivity.this,
                            DeclareWinnerActivity.class
                    );

            startActivity(intent);

        });

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, LoginActivity.class));
            finish();
        });
    }
}