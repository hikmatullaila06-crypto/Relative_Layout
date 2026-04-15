package com.example.relativelayout;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {


    private ImageView imgProfile;
    private TextView txtNama, txtDesc;
    private Button btnFollow;
    private boolean isFollowing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        imgProfile = findViewById(R.id.imgProfile);
        txtNama = findViewById(R.id.txtNama);
        txtDesc = findViewById(R.id.txtDesc);
        btnFollow = findViewById(R.id.btnFollow);


        btnFollow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isFollowing) {

                    isFollowing = true;
                    btnFollow.setText("Following");
                    btnFollow.setBackgroundTintList(ContextCompat.getColorStateList(MainActivity.this, android.R.color.darker_gray));
                    Toast.makeText(MainActivity.this, "Terima kasih telah mengikuti!", Toast.LENGTH_SHORT).show();
                } else {

                    isFollowing = false;
                    btnFollow.setText("Follow");
                    btnFollow.setBackgroundTintList(ContextCompat.getColorStateList(MainActivity.this, android.R.color.holo_red_light));
                }
            }
        });
    }
}
