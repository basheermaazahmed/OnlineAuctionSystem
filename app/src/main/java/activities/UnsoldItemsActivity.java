package activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import java.util.ArrayList;

import database.DatabaseHelper;

public class UnsoldItemsActivity extends AppCompatActivity {

    ListView listUnsold;

    DatabaseHelper databaseHelper;

    ArrayList<String> unsoldList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_unsold_items);

        listUnsold = findViewById(R.id.listUnsold);

        databaseHelper = new DatabaseHelper(this);

        unsoldList = new ArrayList<>();

        Cursor cursor =
                databaseHelper.getUnsoldProducts();

        if (cursor.moveToFirst()) {

            do {

                String productName =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        "product_name"
                                )
                        );

                unsoldList.add(
                        "📦 " + productName +
                                "\nAuction Ended" +
                                "\nNo Bids Received"
                );

            } while (cursor.moveToNext());

        } else {

            unsoldList.add(
                    "No Unsold Items"
            );
        }

        cursor.close();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        unsoldList
                );

        listUnsold.setAdapter(adapter);
    }
}