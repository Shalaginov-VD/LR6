package com.example.lr6;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private DBHelper helper;
    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        helper=new DBHelper(getContext());
        try {
            database=helper.getWritableDatabase();
        } catch (Exception e) {
            e.printStackTrace();
        }

        ArrayList<HashMap<String,String >> products=new ArrayList<>();
        HashMap <String,String> product;
        Cursor cursor=database.rawQuery("SELECT * FROM products", null);
        cursor.moveToFirst();
        while (!cursor.isAfterLast()){
            product=new HashMap<>();
            product.put("name",cursor.getString(1));
            product.put("description",cursor.getString(2));
            product.put("price",cursor.getString(3));
            products.add(product);
            cursor.moveToNext();
        }
        cursor.close();

        SimpleAdapter adapter=new SimpleAdapter(
                getContext();
                products, android.R.layout.listview_item,
                new String[]{"name","description","price"},
                new int[]{android.R.id.text1, android.R.id.text2}
        );
        listView.setAdapter(adapter);

    }
}