package com.example.lr6;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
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
    private Button foodBtn, clothesBtn, toysBtn;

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

        listView=findViewById(R.id.list1);
        foodBtn=findViewById(R.id.button);
        clothesBtn=findViewById(R.id.button2);
        toysBtn=findViewById(R.id.button3);

        helper=new DBHelper(MainActivity.this);
        try {
            database=helper.getWritableDatabase();
        } catch (Exception e) {
            e.printStackTrace();
        }

        foodBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ArrayList<HashMap<String,String >> products=new ArrayList<>();
                HashMap <String,String> product;
                Cursor cursor=database.rawQuery("SELECT * FROM products WHERE category_id = 1", null);
                cursor.moveToFirst();
                while (!cursor.isAfterLast()){
                    product=new HashMap<>();
                    product.put("name",cursor.getString(1));
                    product.put("description",cursor.getString(2));
                    product.put("price",cursor.getString(3)+" руб.");
                    products.add(product);
                    cursor.moveToNext();
                }
                cursor.close();

                SimpleAdapter adapter=new SimpleAdapter(
                        MainActivity.this,
                        products, R.layout.listview_item,
                        new String[]{"name","description","price"},
                        new int[]{R.id.textProductName, R.id.textProductDescription, R.id.textProductPrice}
                );
                listView.setAdapter(adapter);
            }
        });

        clothesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<HashMap<String,String >> products=new ArrayList<>();
                HashMap <String,String> product;
                Cursor cursor=database.rawQuery("SELECT * FROM products WHERE category_id = 2", null);
                cursor.moveToFirst();
                while (!cursor.isAfterLast()){
                    product=new HashMap<>();
                    product.put("name",cursor.getString(1));
                    product.put("description",cursor.getString(2));
                    product.put("price",cursor.getString(3)+" руб.");
                    products.add(product);
                    cursor.moveToNext();
                }
                cursor.close();

                SimpleAdapter adapter=new SimpleAdapter(
                        MainActivity.this,
                        products, R.layout.listview_item,
                        new String[]{"name","description","price"},
                        new int[]{R.id.textProductName, R.id.textProductDescription, R.id.textProductPrice}
                );
                listView.setAdapter(adapter);
            }
        });

        toysBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<HashMap<String,String >> products=new ArrayList<>();
                HashMap <String,String> product;
                Cursor cursor=database.rawQuery("SELECT * FROM products WHERE category_id = 3", null);
                cursor.moveToFirst();
                while (!cursor.isAfterLast()){
                    product=new HashMap<>();
                    product.put("name",cursor.getString(1));
                    product.put("description",cursor.getString(2));
                    product.put("price",cursor.getString(3)+" руб.");
                    products.add(product);
                    cursor.moveToNext();
                }
                cursor.close();

                SimpleAdapter adapter=new SimpleAdapter(
                        MainActivity.this,
                        products, R.layout.listview_item,
                        new String[]{"name","description","price"},
                        new int[]{R.id.textProductName, R.id.textProductDescription, R.id.textProductPrice}
                );
                listView.setAdapter(adapter);
            }
        });
    }
}