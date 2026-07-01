package database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "AuctionDB";
    private static final int DATABASE_VERSION = 7;

    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_USERS_TABLE =
                "CREATE TABLE users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT," +
                        "email TEXT," +
                        "phone TEXT," +
                        "password TEXT)";

        String CREATE_PRODUCTS_TABLE =
                "CREATE TABLE products (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "product_name TEXT," +
                        "base_price TEXT," +
                        "start_time TEXT," +
                        "end_time TEXT," +
                        "status TEXT DEFAULT 'ACTIVE')";

        String CREATE_BIDS_TABLE =
                "CREATE TABLE bids (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "user_email TEXT," +
                        "product_name TEXT," +
                        "bid_amount TEXT)";

        String CREATE_WINNERS_TABLE =
                "CREATE TABLE winners (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "product_name TEXT," +
                        "winner_email TEXT," +
                        "winning_amount TEXT)";

        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_PRODUCTS_TABLE);
        db.execSQL(CREATE_BIDS_TABLE);
        db.execSQL(CREATE_WINNERS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS products");
        db.execSQL("DROP TABLE IF EXISTS bids");
        db.execSQL("DROP TABLE IF EXISTS winners");

        onCreate(db);
    }

    // Register User
    public boolean insertUser(String name,
                              String email,
                              String phone,
                              String password) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("name", name);
        values.put("email", email);
        values.put("phone", phone);
        values.put("password", password);

        long result =
                db.insert(
                        "users",
                        null,
                        values
                );

        return result != -1;
    }

    // Login User
    public boolean checkUser(String email,
                             String password) {

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM users WHERE email=? AND password=?",
                        new String[]{email, password}
                );

        boolean exists =
                cursor.getCount() > 0;

        cursor.close();

        return exists;
    }
    // Add Product
    public boolean addProduct(String productName,
                              String basePrice,
                              String startTime,
                              String endTime) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("product_name", productName);
        values.put("base_price", basePrice);
        values.put("start_time", startTime);
        values.put("end_time", endTime);

        long result =
                db.insert(
                        "products",
                        null,
                        values
                );

        return result != -1;
    }

    // Get All Products
    public Cursor getAllProducts() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM products",
                null
        );
    }

    // Add Bid
    public boolean addBid(String userEmail,
                          String productName,
                          String bidAmount) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("user_email", userEmail);
        values.put("product_name", productName);
        values.put("bid_amount", bidAmount);

        long result =
                db.insert(
                        "bids",
                        null,
                        values
                );

        return result != -1;
    }

    // Get All Bids
    public Cursor getAllBids() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM bids",
                null
        );
    }

    // Declare Winner
    public boolean declareWinner(String productName,
                                 String winnerEmail,
                                 String winningAmount) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("product_name", productName);
        values.put("winner_email", winnerEmail);
        values.put("winning_amount", winningAmount);

        long result =
                db.insert(
                        "winners",
                        null,
                        values
                );

        if (result != -1) {

            ContentValues productValues =
                    new ContentValues();

            productValues.put(
                    "status",
                    "SOLD"
            );

            db.update(
                    "products",
                    productValues,
                    "product_name=?",
                    new String[]{productName}
            );
        }

        return result != -1;
    }

    // Get Winners
    public Cursor getAllWinners() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM winners",
                null
        );
    }
    // Get Active Products
    public Cursor getActiveProducts() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM products WHERE status='ACTIVE'",
                null
        );
    }

    // Get Highest Bid For Specific Product
    public Cursor getHighestBidForProduct(String productName) {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM bids WHERE product_name=? " +
                        "ORDER BY CAST(bid_amount AS INTEGER) DESC LIMIT 1",
                new String[]{productName}
        );
    }

    // Get Highest Bid
    public Cursor getHighestBid() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM bids ORDER BY CAST(bid_amount AS INTEGER) DESC LIMIT 1",
                null
        );
    }

    // Mark Product as Unsold
    public void markProductUnsold(String productName) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("status", "UNSOLD");

        db.update(
                "products",
                values,
                "product_name=?",
                new String[]{productName}
        );
    }

    // Get Unsold Products
    public Cursor getUnsoldProducts() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM products WHERE status='UNSOLD'",
                null
        );
    }
    // Check Whether Product Has Bids
    public boolean hasBids(String productName) {

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM bids WHERE product_name=?",
                        new String[]{productName}
                );

        boolean exists =
                cursor.getCount() > 0;

        cursor.close();

        return exists;
    }

    // Get User Details
    public Cursor getUserDetails(String email) {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM users WHERE email=?",
                new String[]{email}
        );
    }

    // Update Product Status
    public void updateProductStatus(String productName,
                                    String status) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("status", status);

        db.update(
                "products",
                values,
                "product_name=?",
                new String[]{productName}
        );
    }
}