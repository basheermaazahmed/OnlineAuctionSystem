package activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import database.DatabaseHelper;

public class WinnerActivity extends AppCompatActivity {

    TextView tvWinner;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_winner);

        tvWinner = findViewById(R.id.tvWinner);

        databaseHelper = new DatabaseHelper(this);

        Cursor cursor = databaseHelper.getAllWinners();

        StringBuilder winners = new StringBuilder();

        if (cursor.moveToFirst()) {

            do {

                String productName =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("product_name")
                        );

                String winnerEmail =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("winner_email")
                        );

                String winningAmount =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("winning_amount")
                        );

                winners.append("🏆 PRODUCT : ")
                        .append(productName)
                        .append("\n\nWINNER : ")
                        .append(winnerEmail)
                        .append("\n\nAMOUNT : ₹")
                        .append(winningAmount)
                        .append("\n\n----------------------\n\n");

            } while (cursor.moveToNext());

            tvWinner.setText(winners.toString());

        } else {

            tvWinner.setText("No Winners Declared Yet");

        }

        cursor.close();
    }
}