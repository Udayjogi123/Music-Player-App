package com.ws.example.musicplayer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.ws.example.musicplayer.VideoPlayerActivity;

public class MainActivity extends AppCompatActivity {
    Button btnAudio, btnVideo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAudio = findViewById(R.id.btnAudio);
        btnVideo = findViewById(R.id.btnVideo);

        btnAudio.setOnClickListener(v -> startActivity(new Intent(this, AudioPlayerActivity.class)));
        btnVideo.setOnClickListener(v -> startActivity(new Intent(this, VideoPlayerActivity.class)));
    }
}
