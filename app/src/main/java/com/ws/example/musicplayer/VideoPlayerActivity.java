package com.ws.example.musicplayer;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.VideoView;
import android.widget.MediaController;
import androidx.appcompat.app.AppCompatActivity;

public class VideoPlayerActivity extends AppCompatActivity {
    ListView videoListView;
    VideoView videoView;
    String[] videoTitles = {"video1", "video2"}; // in raw/video1.mp4 etc.
    int[] videoRes = {R.raw.video2, R.raw.enemysong};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        videoView = findViewById(R.id.videoView);
        videoListView = findViewById(R.id.videoListView);

        VideoAdapter adapter = new VideoAdapter(this, videoTitles);
        videoListView.setAdapter(adapter);

        MediaController mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);

        videoListView.setOnItemClickListener((parent, view, position, id) -> {
            String path = "android.resource://" + getPackageName() + "/" + videoRes[position];
            videoView.setVideoURI(Uri.parse(path));
            videoView.start();
        });
    }
}
