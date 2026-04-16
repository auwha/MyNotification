package com.example.mynotification;

import static com.example.mynotification.MainActivity.TAG;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.Log;
import android.widget.ImageView;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class MyAsyncTask extends AsyncTask<String, String, Bitmap> {
    private ProgressDialog dialog;
    private Context context;
    private ImageView imageView;

    public MyAsyncTask(Context context, ImageView imageView) {
        this.context = context;
        this.imageView = imageView;
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();

        dialog = new ProgressDialog(context);
        dialog.setMessage("##########");
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setIndeterminate(true);
        dialog.show();

        Log.d(TAG, "onPreExecute: ");
    }

    @Override
    protected Bitmap doInBackground(String... strings) {
//        Bitmap image;
//        try {
//            URL url = new URL(strings[0]);
//            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
//            httpURLConnection.connect();
//            image = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
//            Log.d(TAG, "doInBackground() called with: strings = [" + strings + "]");
//            dialog.setProgress(50);
//            try {
//                Thread.sleep(5000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return image;
        return DownloadFromNetwork.downloadImage(strings[0]);
    }

    @Override
    protected void onPostExecute(Bitmap bitmap) {
        super.onPostExecute(bitmap);

        if (dialog != null) {
            dialog.cancel();
            dialog.dismiss();
        }

        if (imageView != null && bitmap != null) {
            Log.d(MainActivity.TAG, "onPostExecute() called with: bitmap = [" + bitmap + "]");
            imageView.setImageBitmap(bitmap);
        }
    }
}
