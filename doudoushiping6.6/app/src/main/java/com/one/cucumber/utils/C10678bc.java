package com.one.cucumber.utils;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Environment;
import java.io.File;
import java.io.IOException;

/* renamed from: com.one.cucumber.utils.bc */
/* loaded from: classes4.dex */
public class C10678bc {

    /* renamed from: a */
    public static final int f36266a = 1280;

    /* renamed from: b */
    private static final int f36267b = Color.argb(153, 255, 255, 255);

    /* renamed from: a */
    public static Bitmap m36362a(String str, Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        return m36356f(str, bitmap, bitmap2, m36366a(i), m36366a(i2));
    }

    /* renamed from: b */
    public static Bitmap m36360b(String str, Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        return m36356f(str, bitmap, bitmap2, (bitmap.getWidth() - bitmap2.getWidth()) - m36366a(i), (bitmap.getHeight() - bitmap2.getHeight()) - m36366a(i2));
    }

    /* renamed from: c */
    public static Bitmap m36359c(String str, Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        return m36356f(str, bitmap, bitmap2, (bitmap.getWidth() - bitmap2.getWidth()) - m36366a(i), m36366a(i2));
    }

    /* renamed from: d */
    public static Bitmap m36358d(String str, Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        return m36356f(str, bitmap, bitmap2, m36366a(i), (bitmap.getHeight() - bitmap2.getHeight()) - m36366a(i2));
    }

    /* renamed from: a */
    public static Bitmap m36363a(String str, Bitmap bitmap, Bitmap bitmap2) {
        return m36356f(str, bitmap, bitmap2, (bitmap.getWidth() - bitmap2.getWidth()) / 2, (bitmap.getHeight() - bitmap2.getHeight()) / 2);
    }

    /* renamed from: f */
    private static Bitmap m36356f(String str, Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        return m36364a(bitmap, bitmap2, str, i, i2);
    }

    /* renamed from: a */
    private static Bitmap m36364a(Bitmap bitmap, Bitmap bitmap2, String str, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap2, i, i2, (Paint) null);
        Paint paint = new Paint(1);
        paint.setColor(f36267b);
        paint.setTextSize(m36366a(7.5f));
        paint.getTextBounds(str, 0, str.length(), new Rect());
        canvas.drawText(str, i + m36366a(26.5f), (i2 + bitmap2.getHeight()) - m36366a(1.125f), paint);
        canvas.save(31);
        canvas.restore();
        return createBitmap;
    }

    /* renamed from: e */
    public static Bitmap m36357e(String str, Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        return m36355g(str, bitmap, bitmap2, m36366a(i), (bitmap.getHeight() - bitmap2.getHeight()) - m36366a(i2));
    }

    /* renamed from: g */
    private static Bitmap m36355g(String str, Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        return m36361b(bitmap, bitmap2, str, i, i2);
    }

    /* renamed from: b */
    private static Bitmap m36361b(Bitmap bitmap, Bitmap bitmap2, String str, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap2, i, i2, (Paint) null);
        Paint paint = new Paint(1);
        paint.setColor(f36267b);
        paint.setTextSize(m36366a(3.0f));
        paint.getTextBounds(str, 0, str.length(), new Rect());
        canvas.drawText(str, i + m36366a(13.0f), (i2 + bitmap2.getHeight()) - m36366a(0.5f), paint);
        canvas.save(31);
        canvas.restore();
        return createBitmap;
    }

    /* renamed from: a */
    public static int m36366a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static boolean m36365a(Bitmap bitmap) {
        String str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath() + File.separator + "capture_" + System.currentTimeMillis() + C10723w.f36402a;
        try {
            C10723w.m36045a(bitmap, str);
            C10680c.m36328a(new File(str));
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
