package com.project.crud;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.project.crud.adapter.User;
import com.project.crud.adapter.UserAdapter;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rView;
    FloatingActionButton fab;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        rView = findViewById(R.id.rView);
        fab  = findViewById(R.id.fab);

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddUserActivity.class);
                startActivity(intent);
            }
        });

        getUsers();

    }

    public  void getUsers()
    {
        //String usersAPI = "http://192.168.1.181:5000/users";
        StringRequest stringRequest = new StringRequest(Request.Method.GET, DBClass.getUsers, response -> {

            try {

                Log.e("Response >> ", response);
                List<User> userList = new ArrayList<>();
                JSONArray jsonArray = new JSONArray(response);

                for (int i =0;i< jsonArray.length();i++)
                {
                    JSONObject jo = jsonArray.getJSONObject(i);
                    User user = new User();

                    user.id = jo.getString("id");
                    user.name = jo.getString("name");
                    user.email = jo.getString("email");
                    user.city = jo.getString("city");

                    userList.add(user);

                }

                rView.setLayoutManager(new LinearLayoutManager(this));
                UserAdapter userAdapter = new UserAdapter(this,userList);
                rView.setAdapter(userAdapter);



            } catch (Exception e) {
                Log.e("Exception >> ", e.toString());
                Toast.makeText(this, "Exception >>", Toast.LENGTH_SHORT).show();
            }

        },error -> {
            Log.e("Error >> ", error.getMessage());
            Toast.makeText(this, "Error >> ", Toast.LENGTH_SHORT).show();
        });

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }


}