package com;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: ۖۢۢۖۢۢۢۢۢۢۖۖۢۖۢۖۖۢۢۖۖۖۖۢۢۢۢۖۢۖ */
/* renamed from: com.lK */
/* loaded from: classes6.dex */
public final class C8041lK {

    /* renamed from: a */
    public static final Paint f26176a = new Paint(6);

    /* renamed from: b */
    public static final Paint f26177b;

    /* renamed from: c */
    public static final Set<String> f26178c;

    /* renamed from: d */
    public static final Lock f26179d;

    static {
        new Paint(7);
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f26178c = hashSet;
        f26179d = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new locksLockC8040lJ();
        Paint paint = new Paint(7);
        f26177b = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: a */
    public static Bitmap.Config m43557a(Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: a */
    public static void m43556a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        f26179d.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f26176a);
            canvas.setBitmap(null);
        } finally {
            f26179d.unlock();
        }
    }

    /* renamed from: b */
    public static Bitmap m43554b(AbstractC3942cI cIVar, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            Log.isLoggable("TransformationUtils", 2);
            return m43553c(cIVar, bitmap, i, i2);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    /* renamed from: c */
    public static Bitmap m43553c(AbstractC3942cI cIVar, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        float min = Math.min(i / bitmap.getWidth(), i2 / bitmap.getHeight());
        int round = Math.round(bitmap.getWidth() * min);
        int round2 = Math.round(bitmap.getHeight() * min);
        if (bitmap.getWidth() == round && bitmap.getHeight() == round2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        Bitmap a = cIVar.mo34251a((int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), m43557a(bitmap));
        a.setHasAlpha(bitmap.hasAlpha());
        if (Log.isLoggable("TransformationUtils", 2)) {
            bitmap.getWidth();
            bitmap.getHeight();
            a.getWidth();
            a.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.setScale(min, min);
        m43556a(bitmap, a, matrix);
        return a;
    }

    /* renamed from: a */
    public static Bitmap m43555a(AbstractC3942cI cIVar, Bitmap bitmap, int i, int i2) {
        float f;
        float f2;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f3 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            f2 = i2 / bitmap.getHeight();
            f3 = (i - (bitmap.getWidth() * f2)) * 0.5f;
            f = 0.0f;
        } else {
            f2 = i / bitmap.getWidth();
            f = (i2 - (bitmap.getHeight() * f2)) * 0.5f;
        }
        matrix.setScale(f2, f2);
        matrix.postTranslate((int) (f3 + 0.5f), (int) (f + 0.5f));
        Bitmap a = cIVar.mo34251a(i, i2, m43557a(bitmap));
        a.setHasAlpha(bitmap.hasAlpha());
        m43556a(bitmap, a, matrix);
        return a;
    }
}
