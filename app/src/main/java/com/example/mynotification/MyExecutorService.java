package com.example.mynotification;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyExecutorService {
    private Activity activity;
    private ProgressBar progressBar;
    private ImageView imageView;

    public MyExecutorService(Activity activity, ProgressBar progressBar, ImageView imageView) {
        this.activity = activity;
        this.progressBar = progressBar;
        this.imageView = imageView;
    }

    public void execute(String imageSrc) {
        ExecutorService service = Executors.newSingleThreadExecutor();
        service.execute(() -> {
            // onPreExecute
            activity.runOnUiThread(() -> {
                progressBar.setVisibility(View.VISIBLE);
            });

            Bitmap image = DownloadFromNetwork.downloadImage(imageSrc);

            // onPostExecute
            activity.runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                imageView.setImageBitmap(image);
            });
        });
        service.shutdown();
    }
}
