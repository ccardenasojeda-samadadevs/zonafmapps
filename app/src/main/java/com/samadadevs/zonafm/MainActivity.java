package com.samadadevs.zonafm;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;

public class MainActivity extends AppCompatActivity {

    private ExoPlayer player;
    private String url = "https://sonicpanel.chileservidores.cl/9302/stream"; // cambia por el link real de tu radio

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Ajuste de padding por los insets del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencias a los botones
        Button playButton = findViewById(R.id.btnPlay);
        Button stopButton = findViewById(R.id.btnStop);
        LottieAnimationView animationView = findViewById(R.id.lottieAnimationViewFrecuencia);
        boolean isPlaying = animationView.isAnimating();
        if(!isPlaying)animationView.cancelAnimation(); //detiene la animacion
        // Play
        playButton.setOnClickListener(v -> {
            if (player == null) {
                player = new ExoPlayer.Builder(this).build();
                MediaItem mediaItem = MediaItem.fromUri(Uri.parse(url));
                player.setMediaItem(mediaItem);
                player.prepare();
                player.play();
                // Reproducir animacion
                animationView.playAnimation();
                //playButton.setPressed(true);
                playButton.setEnabled(false);
                stopButton.setEnabled(true);
                Toast.makeText(this, "Reproduciendo...", Toast.LENGTH_SHORT).show();
            } else if (!player.isPlaying()) {
                // Reproducir animación
                animationView.playAnimation();
                player.play();
                //playButton.setPressed(true);
                playButton.setEnabled(false);
                stopButton.setEnabled(true);
                Toast.makeText(this, "Reproduciendo...", Toast.LENGTH_SHORT).show();
            }
        });

        // Acción Stop (pausa la radio)
        stopButton.setOnClickListener(v -> {
            if (player != null && player.isPlaying()) {
                player.pause();
                animationView.cancelAnimation(); //detiene la animacion
                //playButton.setPressed(false);
                //stopButton.setPressed(true);
                playButton.setEnabled(true);
                stopButton.setEnabled(false);
                Toast.makeText(this, "Detenido", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) {
            player.release();
            player = null;
        }
    }
}