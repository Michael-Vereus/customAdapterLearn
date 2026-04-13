package com.mika.customadapternation.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.mika.customadapternation.R;

public class NationAdapter extends BaseAdapter {
    Context fromContext;
    String nationList[];
    int nationFlagList[];
    LayoutInflater inflater;

    public NationAdapter(Context currentContext, String[] nationList, int[] nationFlagList){
        this.fromContext = currentContext;
        this.nationList = nationList;
        this.nationFlagList = nationFlagList;
        inflater = (LayoutInflater.from(currentContext));
    }

    @Override
    public int getCount() {
        return nationList.length;
    }

    @Override
    public Object getItem(int position) {
        return nationList[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.nation_row, null); // get the layout for assembling the row
        TextView nationName =  (TextView) convertView.findViewById(R.id.nationName); // get the txt view id from the row layout
        ImageView nationFlag = (ImageView) convertView.findViewById(R.id.nationFlag); // same here but for nation flag
        // for set - ing the image and placehodler / caption aka the name
        nationName.setText(nationList[position]);
        nationFlag.setImageResource(nationFlagList[position]);
        return convertView;
    }
}
