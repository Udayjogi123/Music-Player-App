package com.ws.example.musicplayer;

import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;

public class AudioAdapter extends ArrayAdapter<String> {
    Context context;
    String[] titles;

    public AudioAdapter(Context context, String[] titles) {
        super(context, R.layout.item_audio, titles);
        this.context = context;
        this.titles = titles;
    }

    public View getView(int pos, View convertView, ViewGroup parent) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_audio, parent, false);
        ((TextView) view.findViewById(R.id.audioTitle)).setText(titles[pos]);
        return view;
    }
}
