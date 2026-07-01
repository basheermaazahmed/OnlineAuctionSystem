package activities;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineauctionsystem.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import database.DatabaseHelper;

public class AddProductActivity extends AppCompatActivity {

    EditText etProductName,
            etBasePrice,
            etStartTime,
            etEndTime;

    Button btnAddProduct;

    DatabaseHelper databaseHelper;

    Calendar calendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_product);

        etProductName = findViewById(R.id.etProductName);
        etBasePrice = findViewById(R.id.etBasePrice);
        etStartTime = findViewById(R.id.etStartTime);
        etEndTime = findViewById(R.id.etEndTime);

        btnAddProduct = findViewById(R.id.btnAddProduct);

        databaseHelper = new DatabaseHelper(this);

        etStartTime.setFocusable(false);
        etEndTime.setFocusable(false);

        etStartTime.setOnClickListener(v -> {
            showDateTimePicker(etStartTime);
        });

        etEndTime.setOnClickListener(v -> {
            showDateTimePicker(etEndTime);
        });

        btnAddProduct.setOnClickListener(v -> {

            String productName =
                    etProductName.getText().toString().trim();

            String basePrice =
                    etBasePrice.getText().toString().trim();

            String startTime =
                    etStartTime.getText().toString().trim();

            String endTime =
                    etEndTime.getText().toString().trim();

            if (productName.isEmpty()
                    || basePrice.isEmpty()
                    || startTime.isEmpty()
                    || endTime.isEmpty()) {

                Toast.makeText(
                        AddProductActivity.this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                boolean inserted =
                        databaseHelper.addProduct(
                                productName,
                                basePrice,
                                startTime,
                                endTime
                        );

                if (inserted) {

                    Toast.makeText(
                            AddProductActivity.this,
                            "Product Added Successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    etProductName.setText("");
                    etBasePrice.setText("");
                    etStartTime.setText("");
                    etEndTime.setText("");

                } else {

                    Toast.makeText(
                            AddProductActivity.this,
                            "Failed To Add Product",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
    private void showDateTimePicker(EditText editText) {

        Calendar selectedDate = Calendar.getInstance();

        DatePickerDialog datePickerDialog =
                new DatePickerDialog(
                        AddProductActivity.this,
                        (view, year, month, dayOfMonth) -> {

                            selectedDate.set(Calendar.YEAR, year);
                            selectedDate.set(Calendar.MONTH, month);
                            selectedDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                            TimePickerDialog timePickerDialog =
                                    new TimePickerDialog(
                                            AddProductActivity.this,
                                            (timeView, hourOfDay, minute) -> {

                                                selectedDate.set(Calendar.HOUR_OF_DAY, hourOfDay);
                                                selectedDate.set(Calendar.MINUTE, minute);
                                                selectedDate.set(Calendar.SECOND, 0);

                                                SimpleDateFormat sdf =
                                                        new SimpleDateFormat(
                                                                "dd-MM-yyyy HH:mm",
                                                                Locale.getDefault()
                                                        );

                                                editText.setText(
                                                        sdf.format(selectedDate.getTime())
                                                );

                                            },
                                            calendar.get(Calendar.HOUR_OF_DAY),
                                            calendar.get(Calendar.MINUTE),
                                            true
                                    );

                            timePickerDialog.show();

                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                );

        datePickerDialog.show();
    }
}