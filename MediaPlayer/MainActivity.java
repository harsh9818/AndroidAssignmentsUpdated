package com.example.practice7;

import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    MediaPlayer mp;
    Button btnPlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPlay               = findViewById(R.id.btnPlay);
        Button btnStop        = findViewById(R.id.btnStop);
        TextView tvSongName   = findViewById(R.id.tvSongName);
        TextView tvArtistName = findViewById(R.id.tvArtistName);
        ImageView imgArtist   = findViewById(R.id.imgArtist);

        tvSongName.setText("My Song");
        tvArtistName.setText("My Artist");
        imgArtist.setImageResource(R.drawable.artist1);

        mp = MediaPlayer.create(this, R.raw.song1);

        btnPlay.setOnClickListener(v -> playPause());
        btnStop.setOnClickListener(v -> stopSong());
    }

    private void playPause() {
        if (mp.isPlaying()) {
            mp.pause();
            btnPlay.setText("Play");
            Toast.makeText(this, "Paused", Toast.LENGTH_SHORT).show();
        } else {
            mp.start();
            btnPlay.setText("Pause");
            Toast.makeText(this, "Playing", Toast.LENGTH_SHORT).show();
        }
    }

    private void stopSong() {
        mp.stop();
        mp = MediaPlayer.create(this, R.raw.song1);
        btnPlay.setText("Play");
        Toast.makeText(this, "Stopped", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mp != null) {
            mp.release();
            mp = null;
        }
    }
}