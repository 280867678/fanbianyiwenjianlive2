package com.wasai.apk.p436j;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.ThumbnailUtils;
import com.wasai.apk.p427b.Constant;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: BitmapUtil.java */
/* renamed from: com.wasai.apk.j.c */
/* loaded from: classes2.dex */
public class C6041c {
    /* renamed from: a */
    public static File m3888a(File file) {
        Bitmap b = m3884b(file);
        Bitmap a = m3891a(b, 32768);
        b.recycle();
        if (file.getName().toLowerCase().endsWith(".png")) {
            return m3889a(a, Constant.f21971j + "thumb.png");
        }
        return m3889a(a, Constant.f21971j + "thumb.jpg");
    }

    /* renamed from: a */
    public static File m3892a(Bitmap bitmap) {
        Bitmap a = m3891a(bitmap, 32768);
        return m3889a(a, Constant.f21971j + "thumb.png");
    }

    /* renamed from: b */
    public static Bitmap m3884b(File file) {
        return BitmapFactory.decodeFile(file.getPath());
    }

    /* renamed from: a */
    public static Bitmap m3891a(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        double a = m3893a(bitmap.getWidth(), bitmap.getHeight(), i);
        return m3890a(bitmap, (int) (bitmap.getWidth() * a), (int) (bitmap.getHeight() * a));
    }

    /* renamed from: a */
    private static double m3893a(int i, int i2, int i3) {
        return Math.sqrt(i3 / ((i * 4) * i2));
    }

    /* renamed from: a */
    private static Bitmap m3890a(Bitmap bitmap, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight() / i;
        int i4 = width / i2;
        if (height < i4) {
            i4 = height;
        }
        if (i4 > 0) {
            i3 = i4;
        }
        options.inSampleSize = LogarithmUtil.m3846b(i3, 2);
        options.inJustDecodeBounds = false;
        try {
            byte[] c = m3883c(bitmap);
            return BitmapFactory.decodeByteArray(c, 0, c.length, options);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    private static byte[] m3883c(Bitmap bitmap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    /* renamed from: a */
    public static Bitmap m3887a(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i4 = options.outHeight;
        int i5 = options.outWidth / i;
        int i6 = i4 / i2;
        if (i5 < i6) {
            i6 = i5;
        }
        if (i6 > 0) {
            i3 = i6;
        }
        options.inSampleSize = i3;
        options.inJustDecodeBounds = false;
        return ThumbnailUtils.extractThumbnail(BitmapFactory.decodeFile(str, options), i, i2, 2);
    }

    /* renamed from: a */
    public static File m3889a(Bitmap bitmap, String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            C6043h.m3861b(file.getParent());
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                return null;
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static File m3885b(Bitmap bitmap, String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                return null;
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static File m3882c(Bitmap bitmap, String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                return null;
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static Bitmap m3886b(Bitmap bitmap) {
        Paint paint = new Paint();
        paint.setColor(-1);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }
}
