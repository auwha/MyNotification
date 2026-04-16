package com.example.mynotification;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class DownloadFromNetwork {
    public static Bitmap downloadImage(String url) {
        Bitmap bm = null;
        try {
            InputStream inputStream = new URL(url).openStream();
            bm = BitmapFactory.decodeStream(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return bm;
    }
}
