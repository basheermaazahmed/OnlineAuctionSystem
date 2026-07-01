package activities;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import java.util.ArrayList;

import database.DatabaseHelper;

public class ProductActivity extends AppCompatActivity {

    ListView listProducts;
    DatabaseHelper databaseHelper;

    ArrayList<String> productList;
    ArrayList<String> productNames;
    ArrayList<String> endTimes;

    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        userEmail = getIntent().getStringExtra("user_email");

        listProducts = findViewById(R.id.listProducts);

        databaseHelper = new DatabaseHelper(this);

        loadProducts();

        listProducts.setOnItemClickListener((parent, view, position, id) -> {

            if (productNames.size() == 0) {
                return;
            }

            Intent intent = new Intent(
                    ProductActivity.this,
                    BidActivity.class
            );

            intent.putExtra("product_name", productNames.get(position));
            intent.putExtra("user_email", userEmail);

            startActivity(intent);
        });
    }

    private void loadProducts() {

        productList = new ArrayList<>();
        productNames = new ArrayList<>();
        endTimes = new ArrayList<>();

        Cursor cursor = databaseHelper.getActiveProducts();

        if (cursor.moveToFirst()) {

            do {

                String productName =
                        cursor.getString(cursor.getColumnIndexOrThrow("product_name"));

                String basePrice =
                        cursor.getString(cursor.getColumnIndexOrThrow("base_price"));

                String endTime =
                        cursor.getString(cursor.getColumnIndexOrThrow("end_time"));

                productNames.add(productName);
                endTimes.add(endTime);

                productList.add(
                        "📦 " + productName +
                                "\nBase Price : ₹" + basePrice +
                                "\nAuction Ends : " + endTime
                );

            } while (cursor.moveToNext());

        } else {

            productList.add("No Active Products Available");
        }

        cursor.close();

        ProductAdapter adapter =
                new ProductAdapter(
                        this,
                        productList,
                        endTimes
                );

        listProducts.setAdapter(adapter);
    }
}