package com.example.practice6;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    int[] images = {R.drawable.img1, R.drawable.img2,
                    R.drawable.img3, R.drawable.img4};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        TextView tvPage      = findViewById(R.id.tvPage);

        viewPager.setAdapter(new ImageAdapter(images));

        viewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                tvPage.setText((position + 1) + " / " + images.length);
            }
        });
    }
}