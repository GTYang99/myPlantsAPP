package com.example.myplantsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class PlanetAdapter extends ArrayAdapter<Planet> {

    // Using Custom Layouts --> MyCustomAdapter
    // Using Custom Objects --> extends ArrayAdapter<Planet>

    private ArrayList<Planet> planets;
    Context context;

    public PlanetAdapter(ArrayList<Planet> planets, Context context) {
        super(context, R.layout.item_list_layout, planets);
        this.context = context;
        this.planets = planets;
    }

    private static class MyViewHold {
        TextView planetName;
        TextView moonNumber;
        ImageView planetImage;

    }

    // getView(): used to create and reutrn a view for a specific item in the list
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        //default:
        //return super.getView(position, convertView, parent);
        // 1) Get the planet object for the current position
        Planet planet = planets.get(position);

        // 2) Inflate the custom layout
        MyViewHold myViewHold;
        final View result;

        if (convertView == null) {
            myViewHold = new MyViewHold();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(
                    R.layout.item_list_layout,
                    parent,
                    false
            );


            // 3）Finding Views:
            myViewHold.planetName = (TextView) convertView.findViewById(R.id.planet_name);
            myViewHold.moonNumber = (TextView) convertView.findViewById(R.id.moon_number);
            myViewHold.planetImage = (ImageView) convertView.findViewById(R.id.imageView);

            result = convertView;

            convertView.setTag(myViewHold);

        } else {
            // the vies is recycled
            myViewHold = (MyViewHold) convertView.getTag();
            result = convertView;
        }
        myViewHold.planetName.setText(planet.getPlanetName());
        myViewHold.moonNumber.setText(planet.getMoonNumber());
        myViewHold.planetImage.setImageResource(planet.getPlanetImage());

        return result;

    }
}
