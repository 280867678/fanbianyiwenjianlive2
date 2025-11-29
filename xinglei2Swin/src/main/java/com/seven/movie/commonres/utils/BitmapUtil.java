package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.util.Base64;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.Toast;
import com.yalantis1.ucrop1.util.MimeType;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

public class BitmapUtil {
    private static final int SUCCESS = 1;
    private static OnGetImage getImage;
    private static Bitmap mBitmap;

    interface OnGetImage {
        void getImageSuccess(Bitmap bitmap);
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = !drawable.getBounds().isEmpty() ? drawable.getBounds().width() : drawable.getIntrinsicWidth();
        int height = !drawable.getBounds().isEmpty() ? drawable.getBounds().height() : drawable.getIntrinsicHeight();
        if (width <= 0) {
            width = 1;
        }
        if (height <= 0) {
            height = 1;
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    public static Bitmap getBitmapFromNet(Context context, String str) {
        Bitmap bitmap = null;
        if (str.isEmpty() != null) {
            return null;
        }
        try {
            bitmap = BitmapFactory.decodeStream(new URL(str).openStream());
        } catch (Context context2) {
            context2.printStackTrace();
        }
        return Bitmap.createScaledBitmap(bitmap, 150, 150, true);
    }

    public static void url2bitmap(final Activity activity, String str) {
        try {
            URLConnection openConnection = new URL(str).openConnection();
            int contentLength = ((HttpURLConnection) openConnection).getContentLength();
            openConnection.connect();
            InputStream inputStream = openConnection.getInputStream();
            InputStream bufferedInputStream = new BufferedInputStream(inputStream, contentLength);
            Bitmap decodeStream = BitmapFactory.decodeStream(bufferedInputStream);
            bufferedInputStream.close();
            inputStream.close();
            if (decodeStream != null) {
                save2Album(activity, str, decodeStream);
            }
        } catch (String str2) {
            activity.runOnUiThread(new Runnable() {
                public void run() {
                    Toast.makeText(activity, "保存失败", 0).show();
                }
            });
            str2.printStackTrace();
        }
    }

    public static void save2Album(final Activity activity, String str, Bitmap bitmap) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory());
        stringBuilder.append(File.separator);
        stringBuilder.append(Environment.DIRECTORY_DCIM);
        stringBuilder.append(File.separator);
        stringBuilder.append("Camera");
        stringBuilder.append(File.separator);
        String stringBuilder2 = stringBuilder.toString();
        str = str.split("/");
        File file = new File(stringBuilder2, str[str.length - 1]);
        try {
            str = new FileOutputStream(file);
            bitmap.compress(CompressFormat.JPEG, 100, str);
            str.flush();
            str.close();
            onSaveSuccess(activity, file);
        } catch (String str2) {
            activity.runOnUiThread(new Runnable() {
                public void run() {
                    Toast.makeText(activity, "保存失败", 0).show();
                }
            });
            str2.printStackTrace();
        }
    }

    public static boolean save2Album(final Activity activity, Bitmap bitmap) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory());
        stringBuilder.append(File.separator);
        stringBuilder.append(Environment.DIRECTORY_DCIM);
        stringBuilder.append(File.separator);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("shot_");
        stringBuilder3.append(System.currentTimeMillis());
        stringBuilder3.append(".png");
        File file = new File(stringBuilder2, stringBuilder3.toString());
        try {
            OutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            onSaveSuccess(activity, file);
            return true;
        } catch (Bitmap bitmap2) {
            activity.runOnUiThread(new Runnable() {
                public void run() {
                    Toast.makeText(activity, "保存到系统相册失败", 0).show();
                }
            });
            bitmap2.printStackTrace();
            return null;
        }
    }

    public static void onSaveSuccess(final Activity activity, final File file) {
        activity.runOnUiThread(new Runnable() {
            public void run() {
                activity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
                Toast.makeText(activity, "已保存到系统相册", 0).show();
            }
        });
    }

    public static boolean fileCopy(String str, String str2) throws IOException {
        if (!fileExists(str)) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        str = new byte[1024];
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
        while (fileInputStream.read(str) != -1) {
            fileOutputStream.write(str);
        }
        fileInputStream.close();
        fileOutputStream.close();
        return true;
    }

    public static boolean fileExists(String str) {
        return new File(str).exists();
    }

    public static Bitmap createBitmapThumbnail(Bitmap bitmap, boolean z) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (float) 40;
        float f2 = f / ((float) width);
        f /= (float) height;
        Matrix matrix = new Matrix();
        matrix.postScale(f2, f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        if (z) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static String getBitmapCachePath(Bitmap bitmap) {
        String str = "";
        File file = new File(getMahuaImagePath().getAbsolutePath(), "watchedsharecache.png");
        if (file.exists()) {
            file.delete();
        }
        try {
            OutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(CompressFormat.PNG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file.getPath();
        } catch (Bitmap bitmap2) {
            bitmap2.printStackTrace();
            return str;
        } catch (Bitmap bitmap22) {
            bitmap22.printStackTrace();
            return str;
        }
    }

    public static Bitmap getBitmapWithView(View view) {
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        if (VERSION.SDK_INT >= 11) {
            view.measure(MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), MeasureSpec.makeMeasureSpec(view.getHeight(), 1073741824));
            view.layout((int) view.getX(), (int) view.getY(), ((int) view.getX()) + view.getMeasuredWidth(), ((int) view.getY()) + view.getMeasuredHeight());
        } else {
            view.measure(MeasureSpec.makeMeasureSpec(0, 0), MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
        view.draw(canvas);
        return createBitmap;
    }

    public static String getImgBase64(Bitmap bitmap) {
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(CompressFormat.PNG, 100, byteArrayOutputStream);
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
    }

    public static File getMahuaImagePath() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getMahuaFolder());
        stringBuilder.append(File.separator);
        stringBuilder.append(MimeType.MIME_TYPE_PREFIX_IMAGE);
        stringBuilder.append(File.separator);
        File file = new File(stringBuilder.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static String getMahuaFolder() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("huluwaCache");
        return stringBuilder.toString();
    }

    public static Bitmap bitmapRound(Bitmap bitmap, float f) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public static void save2Cache(Activity activity, String str, Bitmap bitmap) {
        String diskCachePath = getDiskCachePath(activity);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(".jpg");
        saveFile2Cache(activity, new File(diskCachePath, stringBuilder.toString()).getPath(), bitmap);
    }

    public static void saveFile2Cache(final Activity activity, String str, Bitmap bitmap) {
        try {
            str = new FileOutputStream(new File(str));
            bitmap.compress(CompressFormat.JPEG, 100, str);
            str.flush();
            str.close();
        } catch (String str2) {
            activity.runOnUiThread(new Runnable() {
                public void run() {
                    Toast.makeText(activity, "保存失败", 0).show();
                }
            });
            str2.printStackTrace();
        }
    }

    public static String getBitmapPath(Activity activity, String str) {
        activity = getDiskCachePath(activity);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(activity);
        stringBuilder.append("/");
        stringBuilder.append(str);
        stringBuilder.append(".jpg");
        return stringBuilder.toString();
    }

    public static String getDiskCachePath(Context context) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            if (Environment.isExternalStorageRemovable()) {
                return context.getCacheDir().getPath();
            }
        }
        return context.getExternalCacheDir().getPath();
    }
}
