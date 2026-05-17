package com.example.se_512_assignment.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.se_512_assignment.CityModel;
import com.example.se_512_assignment.R;

import java.util.ArrayList;

public class CityAdapter extends RecyclerView.Adapter<CityAdapter.viewHolder> {

    ArrayList<CityModel> list;
    Context context;

    public CityAdapter(ArrayList<CityModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.sample_recyclerview, parent, false);
        return new viewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        CityModel model = list.get(position);
        holder.imageView.setImageResource(model.getImage());
        holder.cityName.setText(model.getCityName());
        holder.cityDesc.setText(model.getCityDescription());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // ViewHolder class jo slide 3 mein mention hai
    public class viewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView cityName, cityDesc;

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.iv_city_image);
            cityName = itemView.findViewById(R.id.tv_city_name);
            cityDesc = itemView.findViewById(R.id.tv_city_description);
        }
    }
}
