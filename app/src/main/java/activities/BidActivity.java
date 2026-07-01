package activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import database.DatabaseHelper;

public class BidActivity extends AppCompatActivity {

    EditText etBidAmount;
    Button btnSubmitBid;

    DatabaseHelper databaseHelper;

    String productName;
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bid);

        etBidAmount = findViewById(R.id.etBidAmount);
        btnSubmitBid = findViewById(R.id.btnSubmitBid);

        databaseHelper = new DatabaseHelper(this);

        productName =
                getIntent().getStringExtra("product_name");

        userEmail =
                getIntent().getStringExtra("user_email");

        btnSubmitBid.setOnClickListener(v -> {

            String bidAmount =
                    etBidAmount.getText().toString().trim();

            if (bidAmount.isEmpty()) {

                Toast.makeText(
                        BidActivity.this,
                        "Enter Bid Amount",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                boolean inserted =
                        databaseHelper.addBid(
                                userEmail,
                                productName,
                                bidAmount
                        );

                if (inserted) {

                    Toast.makeText(
                            BidActivity.this,
                            "Bid Submitted Successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    etBidAmount.setText("");

                } else {

                    Toast.makeText(
                            BidActivity.this,
                            "Failed To Submit Bid",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
}