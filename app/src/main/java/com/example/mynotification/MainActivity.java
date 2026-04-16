package com.example.mynotification;

import android.Manifest;
import android.app.NotificationManager;
import android.app.ProgressDialog;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mynotification.databinding.ActivityMainBinding;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    public static final String TAG = "Mar";

    private static final String CHANNEL_ID = "Mar";
    private static final int NOTIFICATION_ID_PROGRESSBAR = 4;
    private NotificationManager notificationManager;
    private String imageSrc = "https://cdn-images.dzcdn.net/images/cover/871b86e043fa25a5e977477665bbca19/500x500-000000-80-0-0.jpg";
    ActivityMainBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityMainBinding.inflate(getLayoutInflater());

        EdgeToEdge.enable(this);
        setContentView(b.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(b.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                requestPermissions(new String[]{ Manifest.permission.POST_NOTIFICATIONS }, 1);
            }
        }

        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.O) {
            MyAsyncTask task = new MyAsyncTask(MainActivity.this, b.imageView);
            task.execute(imageSrc);
            Log.d(TAG, "onCreate: O");
        } else {
            Log.d(TAG, "onCreate: INNE");
            MyExecutorService executorService = new MyExecutorService(MainActivity.this, b.progressBar, b.imageView);
            executorService.execute(imageSrc);
        }
    }
}
