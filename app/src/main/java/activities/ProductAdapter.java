package activities;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.onlineauctionsystem.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import database.DatabaseHelper;

public class ProductAdapter extends ArrayAdapter<String> {

    Context context;
    ArrayList<String> products;
    ArrayList<String> endTimes;

    public ProductAdapter(Context context,
                          ArrayList<String> products,
                          ArrayList<String> endTimes) {

        super(context, 0, products);

        this.context = context;
        this.products = products;
        this.endTimes = endTimes;
    }

    @Override
    public View getView(int position,
                        View convertView,
                        ViewGroup parent) {

        if (convertView == null) {

            convertView =
                    LayoutInflater.from(context)
                            .inflate(
                                    R.layout.row_product,
                                    parent,
                                    false
                            );
        }

        TextView tvProductName =
                convertView.findViewById(R.id.tvProductName);

        TextView tvBasePrice =
                convertView.findViewById(R.id.tvBasePrice);

        TextView tvEndTime =
                convertView.findViewById(R.id.tvEndTime);

        TextView tvTimer =
                convertView.findViewById(R.id.tvTimer);

        String[] lines =
                products.get(position).split("\n");

        if (lines.length >= 3) {

            tvProductName.setText(lines[0]);

            tvBasePrice.setText(lines[1]);

            tvEndTime.setText(lines[2]);

            try {

                SimpleDateFormat sdf =
                        new SimpleDateFormat(
                                "dd-MM-yyyy HH:mm",
                                Locale.getDefault()
                        );

                Date endDate =
                        sdf.parse(endTimes.get(position));

                Date currentDate =
                        new Date();

                long difference =
                        endDate.getTime() -
                                currentDate.getTime();
                if (difference > 0) {

                    new CountDownTimer(
                            difference,
                            1000
                    ) {

                        @Override
                        public void onTick(long millisUntilFinished) {

                            long days =
                                    millisUntilFinished /
                                            (1000 * 60 * 60 * 24);

                            long hours =
                                    (millisUntilFinished %
                                            (1000 * 60 * 60 * 24))
                                            / (1000 * 60 * 60);

                            long minutes =
                                    (millisUntilFinished %
                                            (1000 * 60 * 60))
                                            / (1000 * 60);

                            long seconds =
                                    (millisUntilFinished %
                                            (1000 * 60))
                                            / 1000;

                            String timeLeft;

                            if (days > 0) {

                                timeLeft =
                                        days + "d "
                                                + String.format(
                                                Locale.getDefault(),
                                                "%02dh %02dm %02ds",
                                                hours,
                                                minutes,
                                                seconds
                                        );

                            } else {

                                timeLeft =
                                        String.format(
                                                Locale.getDefault(),
                                                "%02d:%02d:%02d",
                                                hours,
                                                minutes,
                                                seconds
                                        );
                            }

                            tvTimer.setText(
                                    "⏳ Time Left : " + timeLeft
                            );
                        }

                        @Override
                        public void onFinish() {

                            tvTimer.setText("🔴 Auction Ended");

                            DatabaseHelper databaseHelper =
                                    new DatabaseHelper(context);

                            String productName =
                                    lines[0].replace("📦 ", "");

                            if (!databaseHelper.hasBids(productName)) {

                                databaseHelper.updateProductStatus(
                                        productName,
                                        "UNSOLD"
                                );
                            }
                        }

                    }.start();

                } else {

                    tvTimer.setText("🔴 Auction Ended");
                }

            } catch (Exception e) {

                tvTimer.setText("Invalid Date");
            }
        }

        return convertView;
    }
}