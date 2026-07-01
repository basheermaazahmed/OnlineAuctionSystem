package activities;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.onlineauctionsystem.R;

import java.util.ArrayList;

import database.DatabaseHelper;

public class WinnerAdapter extends BaseAdapter {

    Activity activity;
    ArrayList<String> productNames;
    ArrayList<String> winnerEmails;
    ArrayList<String> bidAmounts;

    DatabaseHelper databaseHelper;

    public WinnerAdapter(
            Activity activity,
            ArrayList<String> productNames,
            ArrayList<String> winnerEmails,
            ArrayList<String> bidAmounts) {

        this.activity = activity;
        this.productNames = productNames;
        this.winnerEmails = winnerEmails;
        this.bidAmounts = bidAmounts;

        databaseHelper = new DatabaseHelper(activity);
    }

    @Override
    public int getCount() {
        return productNames.size();
    }

    @Override
    public Object getItem(int position) {
        return productNames.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position,
                        View convertView,
                        ViewGroup parent) {

        LayoutInflater inflater =
                activity.getLayoutInflater();

        View view =
                inflater.inflate(
                        R.layout.row_winner,
                        parent,
                        false
                );

        TextView tvWinnerInfo =
                view.findViewById(R.id.tvWinnerInfo);

        Button btnDeclare =
                view.findViewById(R.id.btnDeclare);

        String productName =
                productNames.get(position);

        String winnerEmail =
                winnerEmails.get(position);

        String bidAmount =
                bidAmounts.get(position);

        tvWinnerInfo.setText(
                "📦 " + productName +
                        "\nWinner : " + winnerEmail +
                        "\nHighest Bid : ₹" + bidAmount
        );

        btnDeclare.setOnClickListener(v -> {

            boolean declared =
                    databaseHelper.declareWinner(
                            productName,
                            winnerEmail,
                            bidAmount
                    );

            if (declared) {

                Toast.makeText(
                        activity,
                        "Winner Declared Successfully",
                        Toast.LENGTH_SHORT
                ).show();

                btnDeclare.setText("SOLD OUT");
                btnDeclare.setEnabled(false);

            } else {

                Toast.makeText(
                        activity,
                        "Failed To Declare Winner",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        return view;
    }
}