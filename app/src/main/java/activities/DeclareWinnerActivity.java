package activities;
import activities.WinnerAdapter;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import java.util.ArrayList;

import database.DatabaseHelper;

public class DeclareWinnerActivity extends AppCompatActivity {

    ListView listWinners;

    DatabaseHelper databaseHelper;

    ArrayList<String> productNames;
    ArrayList<String> winnerEmails;
    ArrayList<String> bidAmounts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_declare_winner);

        listWinners = findViewById(R.id.listWinners);

        databaseHelper = new DatabaseHelper(this);

        productNames = new ArrayList<>();
        winnerEmails = new ArrayList<>();
        bidAmounts = new ArrayList<>();

        Cursor products = databaseHelper.getActiveProducts();

        if (products.moveToFirst()) {

            do {

                String productName =
                        products.getString(
                                products.getColumnIndexOrThrow(
                                        "product_name"
                                )
                        );

                Cursor highestBid =
                        databaseHelper.getHighestBidForProduct(
                                productName
                        );

                if (highestBid.moveToFirst()) {

                    String userEmail =
                            highestBid.getString(
                                    highestBid.getColumnIndexOrThrow(
                                            "user_email"
                                    )
                            );

                    String bidAmount =
                            highestBid.getString(
                                    highestBid.getColumnIndexOrThrow(
                                            "bid_amount"
                                    )
                            );

                    productNames.add(productName);
                    winnerEmails.add(userEmail);
                    bidAmounts.add(bidAmount);
                }

                highestBid.close();

            } while (products.moveToNext());
        }

        products.close();

        WinnerAdapter adapter =
                new WinnerAdapter(
                        this,
                        productNames,
                        winnerEmails,
                        bidAmounts
                );

        listWinners.setAdapter(adapter);
    }
}