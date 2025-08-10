package com.ws.example.musicplayer;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class AudioPlayerActivity extends AppCompatActivity {
    ListView listView;
    String[] audioList = {"song1", "song2"}; // raw/song1.mp3 etc.
    int[] audioRes = {R.raw.hanuman, R.raw.music1, R.raw.darkaria};
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_player);

        listView = findViewById(R.id.audioListView);

        AudioAdapter adapter = new AudioAdapter(this, audioList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            if (mediaPlayer != null) mediaPlayer.release();
            mediaPlayer = MediaPlayer.create(this, audioRes[position]);
            mediaPlayer.start();
        });
    }
}
