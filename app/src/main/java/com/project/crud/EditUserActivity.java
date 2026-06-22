package com.project.crud;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class EditUserActivity extends AppCompatActivity {

    EditText etxtName, etxtEmail, etxtCity;
    String id, name, email, city;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_user);

        etxtName = findViewById(R.id.etxtName);
        etxtEmail = findViewById(R.id.etxtEmail);
        etxtCity = findViewById(R.id.etxtCity);

        id = getIntent().getStringExtra("id");
        name = getIntent().getStringExtra("name");
        email = getIntent().getStringExtra("email");
        city = getIntent().getStringExtra("city");

        etxtName.setText(name);
        etxtEmail.setText(email);
        etxtCity.setText(city);




    }

    public void btnUpdateClick(View view) {

        name = etxtName.getText().toString().trim();
        email = etxtEmail.getText().toString().trim();
        city = etxtCity.getText().toString().trim();

        if (name.isEmpty())
        {
            etxtName.setError("Please Enter Name");
            etxtName.requestFocus();
            return;
        }
        if (email.isEmpty())
        {
            etxtEmail.setError("Please Enter Email");
            etxtEmail.requestFocus();
            return;
        }
        if (city.isEmpty())
        {
            etxtCity.setError("Please Enter City");
            etxtCity.requestFocus();
            return;
        }

        String UpdateUser = DBClass.updateUser+"/"+id;
        StringRequest stringRequest = new StringRequest(Request.Method.PUT,UpdateUser, response ->
        {

            try {
                Log.e("Response >>",response);
                JSONObject jsonObject = new JSONObject(response);

                if(jsonObject.getString("status").equals("success"))
                {
                    Toast.makeText(this, "Record Updated..!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(this, MainActivity.class);
                    startActivity(intent);
                    finish();
                }
                else {
                    Toast.makeText(this, "Failed..!", Toast.LENGTH_SHORT).show();
                }

            } catch (Exception e) {
                Log.e("Exception >> ", e.toString());
                Toast.makeText(this, "Exception >> ", Toast.LENGTH_SHORT).show();
            }
        },error -> {
            Log.e("Error >> ", error.toString());
            Toast.makeText(this, "Error >> ", Toast.LENGTH_SHORT).show();
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams()  {
                Map<String, String> params = new HashMap<>();
                params.put("name", name);
                params.put("email", email);
                params.put("city", city);


                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }
}