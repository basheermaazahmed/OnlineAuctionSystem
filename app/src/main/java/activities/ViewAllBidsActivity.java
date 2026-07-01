package activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import java.util.ArrayList;

import database.DatabaseHelper;

public class ViewAllBidsActivity extends AppCompatActivity {

    ListView listAllBids;

    DatabaseHelper databaseHelper;

    ArrayList<String> bidList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_bids);

        listAllBids = findViewById(R.id.listAllBids);

        databaseHelper = new DatabaseHelper(this);

        bidList = new ArrayList<>();

        Cursor cursor = databaseHelper.getAllBids();

        if(cursor.moveToFirst()) {

            do {

                String productName =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("product_name")
                        );

                String bidAmount =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("bid_amount")
                        );

                bidList.add(
                        "📦 " + productName +
                                "\nBid Amount : ₹" + bidAmount
                );

            } while(cursor.moveToNext());

        } else {

            bidList.add("No Bids Available");

        }

        cursor.close();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        bidList
                );

        listAllBids.setAdapter(adapter);
    }
}