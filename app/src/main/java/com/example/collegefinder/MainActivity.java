package com.example.collegefinder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button mSubmitButton;
    private EditText editText;
    private EditText et1;
    private EditText et2;
    TextView results;
    private Student stu;
    private College cap;
    SharedPreferences sp;

    ListView Clist;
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


        editText = findViewById(R.id.NameId);
        et1 = findViewById(R.id.GPAId);
        et2 = findViewById(R.id.SATId);


        Context mainC = new CollegeActivity();
        sp = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);

        mSubmitButton = (Button)findViewById(R.id.Submit);
        mSubmitButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {


                //Toast.makeText(MainActivity.this,sName , Toast.LENGTH_LONG).show();
                String name = editText.getText().toString().trim();
                //double gpa = Double.parseDouble(et1.getText().toString().trim());
                int SAT = Integer.parseInt(et2.getText().toString().trim());
                Float gpa = Float.parseFloat(et1.getText().toString().trim());
                SharedPreferences.Editor editor = sp.edit();
                editor.putString("Name",name);
                editor.putFloat("gpa", gpa);
                editor.putInt("sat", SAT);
                editor.apply();


                Toast.makeText(MainActivity.this,name , Toast.LENGTH_SHORT).show();


                Intent intent = new Intent(MainActivity.this, CollegeActivity.class);
                //Bundle bundle = new Bundle();
                //bundle.putString("Name", name);
                //intent.putExtras(bundle);
                startActivity(intent);




                //ArrayAdapter<College> CollegeAdapter = new ArrayAdapter<>(mainC, android.R.layout.simple_list_item_1, rc);

                //Clist = findViewById(R.id.Clistview);

                //Clist.setAdapter(CollegeAdapter);


                //some code is going here to check what colleges are available

            }
        });


    }
}