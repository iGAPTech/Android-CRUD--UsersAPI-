package com.project.crud.adapter;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.project.crud.DBClass;
import com.project.crud.EditUserActivity;
import com.project.crud.R;

import org.json.JSONObject;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.MyViewHolder> {

    Context context;
    List<User> userList;


    public UserAdapter(Context context, List<User> userList)
    {
        this.context = context;
        this.userList = userList;
    }

    @NonNull
    @Override
    public UserAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.user,parent,false);
        return  new UserAdapter.MyViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull UserAdapter.MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

        User user =userList.get(position);

        holder.txtId.setText(user.id);
        String id = user.id;

        holder.txtName.setText(user.name);
        holder.txtEmail.setText(user.email);
        holder.txtCity.setText(user.city);

        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "You Clicked on : "+ id, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(context, EditUserActivity.class);
                intent.putExtra("id", user.id);
                intent.putExtra("name", user.name);
                intent.putExtra("email", user.email);
                intent.putExtra("city", user.city);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);

            }
        });

        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "You Clicked on : "+ id, Toast.LENGTH_SHORT).show();

                new AlertDialog.Builder(v.getContext())
                        .setTitle("Delete Confirmation..")
                        .setMessage("Are You Sure to Delete")
                        .setPositiveButton("Yes",(dialog, which) -> {
                            deleteUser(id,position);
                        })
                        .setNegativeButton("No", null)
                        .show();


            }
        });
    }

    public void deleteUser(String id, int position)
    {
        String DeleteUser = DBClass.deleteUser+"/"+id;
        StringRequest stringRequest = new StringRequest(Request.Method.DELETE,DeleteUser,response -> {

            try {

                Log.e("Response >> ", response);

                JSONObject jsonObject = new JSONObject(response);
                if (jsonObject.getString("status").equals("success"))
                {
                    Toast.makeText(context, "User Deleted..!", Toast.LENGTH_SHORT).show();

                    userList.remove(position);
                    notifyItemRemoved(position);


                }
                else{
                    Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show();
                }

            } catch (Exception e) {
                Log.e("Exception >> ", e.toString());
                Toast.makeText(context, "Exception  >> ", Toast.LENGTH_SHORT).show();
            }

        },error -> {

            Log.e("Error >> ", error.toString());
            Toast.makeText(context, "Error >> ", Toast.LENGTH_SHORT).show();

        });

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView txtId, txtName, txtEmail, txtCity;
        ImageButton btnEdit, btnDelete;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            txtId = itemView.findViewById(R.id.txtId);
            txtName = itemView.findViewById(R.id.txtName);
            txtEmail = itemView.findViewById(R.id.txtEmail);
            txtCity = itemView.findViewById(R.id.txtCity);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);


        }
    }
}
