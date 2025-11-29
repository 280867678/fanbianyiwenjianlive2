package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.util.C1995k;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ae */
/* loaded from: classes.dex */
public final class TransformationUtils {

    /* renamed from: a */
    public static final int f12152a = 6;

    /* renamed from: b */
    private static final String f12153b = "TransformationUtils";

    /* renamed from: d */
    private static final int f12155d = 7;

    /* renamed from: f */
    private static final Paint f12157f;

    /* renamed from: h */
    private static final Lock f12159h;

    /* renamed from: c */
    private static final Paint f12154c = new Paint(6);

    /* renamed from: e */
    private static final Paint f12156e = new Paint(7);

    /* renamed from: g */
    private static final Set<String> f12158g = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransformationUtils.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ae$a */
    /* loaded from: classes.dex */
    public interface AbstractC1931a {
        /* renamed from: a */
        void mo24711a(Canvas canvas, Paint paint, RectF rectF);
    }

    /* renamed from: a */
    public static int m24730a(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* renamed from: b */
    public static boolean m24717b(int i) {
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    static {
        f12159h = f12158g.contains(Build.MODEL) ? new ReentrantLock() : new locksLockC1932b();
        f12157f = new Paint(7);
        f12157f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    private TransformationUtils() {
    }

    /* renamed from: a */
    public static Lock m24731a() {
        return f12159h;
    }

    /* renamed from: a */
    public static Bitmap m24720a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        float f;
        float f2;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f3 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            f2 = i2 / bitmap.getHeight();
            f = (i - (bitmap.getWidth() * f2)) * 0.5f;
        } else {
            f2 = i / bitmap.getWidth();
            f3 = (i2 - (bitmap.getHeight() * f2)) * 0.5f;
            f = 0.0f;
        }
        matrix.setScale(f2, f2);
        matrix.postTranslate((int) (f + 0.5f), (int) (f3 + 0.5f));
        Bitmap a = eVar.mo25071a(i, i2, m24716b(bitmap));
        m24726a(bitmap, a);
        m24725a(bitmap, a, matrix);
        return a;
    }

    /* renamed from: b */
    public static Bitmap m24714b(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            if (Log.isLoggable(f12153b, 2)) {
                Log.v(f12153b, "requested target size matches input, returning input");
            }
            return bitmap;
        }
        float min = Math.min(i / bitmap.getWidth(), i2 / bitmap.getHeight());
        int round = Math.round(bitmap.getWidth() * min);
        int round2 = Math.round(bitmap.getHeight() * min);
        if (bitmap.getWidth() == round && bitmap.getHeight() == round2) {
            if (Log.isLoggable(f12153b, 2)) {
                Log.v(f12153b, "adjusted target size matches input, returning input");
            }
            return bitmap;
        }
        Bitmap a = eVar.mo25071a((int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), m24716b(bitmap));
        m24726a(bitmap, a);
        if (Log.isLoggable(f12153b, 2)) {
            Log.v(f12153b, "request: " + i + "x" + i2);
            Log.v(f12153b, "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
            Log.v(f12153b, "toReuse: " + a.getWidth() + "x" + a.getHeight());
            StringBuilder sb = new StringBuilder();
            sb.append("minPct:   ");
            sb.append(min);
            Log.v(f12153b, sb.toString());
        }
        Matrix matrix = new Matrix();
        matrix.setScale(min, min);
        m24725a(bitmap, a, matrix);
        return a;
    }

    /* renamed from: c */
    public static Bitmap m24713c(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable(f12153b, 2)) {
                Log.v(f12153b, "requested target size too big for input, fit centering instead");
            }
            return m24714b(eVar, bitmap, i, i2);
        }
        if (Log.isLoggable(f12153b, 2)) {
            Log.v(f12153b, "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    /* renamed from: a */
    public static void m24726a(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }

    /* renamed from: a */
    public static Bitmap m24727a(@NonNull Bitmap bitmap, int i) {
        if (i == 0) {
            return bitmap;
        }
        try {
            Matrix matrix = new Matrix();
            matrix.setRotate(i);
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Exception e) {
            if (!Log.isLoggable(f12153b, 6)) {
                return bitmap;
            }
            Log.e(f12153b, "Exception when trying to orient image", e);
            return bitmap;
        }
    }

    /* renamed from: a */
    public static Bitmap m24721a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i) {
        if (!m24717b(i)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m24729a(i, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap a = eVar.mo25071a(Math.round(rectF.width()), Math.round(rectF.height()), m24716b(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        a.setHasAlpha(bitmap.hasAlpha());
        m24725a(bitmap, a, matrix);
        return a;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: d */
    public static Bitmap m24712d(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2) {
        int min = Math.min(i, i2);
        float f = min;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float max = Math.max(f / width, f / height);
        float f3 = width * max;
        float f4 = max * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap a = m24723a(eVar, bitmap);
        Bitmap a2 = eVar.mo25071a(min, min, m24728a(bitmap));
        a2.setHasAlpha(true);
        f12159h.lock();
        try {
            Canvas canvas = new Canvas(a2);
            canvas.drawCircle(f2, f2, f2, f12156e);
            canvas.drawBitmap(a, (Rect) null, rectF, f12157f);
            m24724a(canvas);
            f12159h.unlock();
            if (!a.equals(bitmap)) {
                eVar.mo24640a(a);
            }
            return a2;
        } catch (Throwable th) {
            f12159h.unlock();
            throw th;
        }
    }

    /* renamed from: a */
    private static Bitmap m24723a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap) {
        Bitmap.Config a = m24728a(bitmap);
        if (a.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap a2 = eVar.mo25071a(bitmap.getWidth(), bitmap.getHeight(), a);
        new Canvas(a2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return a2;
    }

    @NonNull
    /* renamed from: a */
    private static Bitmap.Config m24728a(@NonNull Bitmap bitmap) {
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            return Bitmap.Config.ARGB_8888;
        }
        return Bitmap.Config.RGBA_F16;
    }

    @Deprecated
    /* renamed from: a */
    public static Bitmap m24719a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, int i, int i2, int i3) {
        return m24715b(eVar, bitmap, i3);
    }

    /* renamed from: b */
    public static Bitmap m24715b(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, final int i) {
        C1995k.m24185a(i > 0, "roundingRadius must be greater than 0.");
        return m24718a(eVar, bitmap, new AbstractC1931a() { // from class: com.bumptech.glide.load.resource.bitmap.ae.1
            @Override // com.bumptech.glide.load.resource.bitmap.TransformationUtils.AbstractC1931a
            /* renamed from: a */
            public void mo24711a(Canvas canvas, Paint paint, RectF rectF) {
                int i2 = i;
                canvas.drawRoundRect(rectF, i2, i2, paint);
            }
        });
    }

    /* renamed from: a */
    public static Bitmap m24722a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, final float f, final float f2, final float f3, final float f4) {
        return m24718a(eVar, bitmap, new AbstractC1931a() { // from class: com.bumptech.glide.load.resource.bitmap.ae.2
            @Override // com.bumptech.glide.load.resource.bitmap.TransformationUtils.AbstractC1931a
            /* renamed from: a */
            public void mo24711a(Canvas canvas, Paint paint, RectF rectF) {
                Path path = new Path();
                float f5 = f;
                float f6 = f2;
                float f7 = f3;
                float f8 = f4;
                path.addRoundRect(rectF, new float[]{f5, f5, f6, f6, f7, f7, f8, f8}, Path.Direction.CW);
                canvas.drawPath(path, paint);
            }
        });
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private static Bitmap m24718a(@NonNull BitmapPool eVar, @NonNull Bitmap bitmap, AbstractC1931a aVar) {
        Bitmap.Config a = m24728a(bitmap);
        Bitmap a2 = m24723a(eVar, bitmap);
        Bitmap a3 = eVar.mo25071a(a2.getWidth(), a2.getHeight(), a);
        a3.setHasAlpha(true);
        BitmapShader bitmapShader = new BitmapShader(a2, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, a3.getWidth(), a3.getHeight());
        f12159h.lock();
        try {
            Canvas canvas = new Canvas(a3);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            aVar.mo24711a(canvas, paint, rectF);
            m24724a(canvas);
            f12159h.unlock();
            if (!a2.equals(bitmap)) {
                eVar.mo24640a(a2);
            }
            return a3;
        } catch (Throwable th) {
            f12159h.unlock();
            throw th;
        }
    }

    /* renamed from: a */
    private static void m24724a(Canvas canvas) {
        canvas.setBitmap(null);
    }

    @NonNull
    /* renamed from: b */
    private static Bitmap.Config m24716b(@NonNull Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: a */
    private static void m24725a(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2, Matrix matrix) {
        f12159h.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f12154c);
            m24724a(canvas);
        } finally {
            f12159h.unlock();
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    static void m24729a(int i, Matrix matrix) {
        switch (i) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                return;
            case 3:
                matrix.setRotate(180.0f);
                return;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                return;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                return;
            case 6:
                matrix.setRotate(90.0f);
                return;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                return;
            case 8:
                matrix.setRotate(-90.0f);
                return;
            default:
                return;
        }
    }

    /* compiled from: TransformationUtils.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ae$b  reason: invalid class name */
    /* loaded from: classes.dex */
    private static final class locksLockC1932b implements Lock {
        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }

        locksLockC1932b() {
        }

        @Override // java.util.concurrent.locks.Lock
        @NonNull
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }
    }
}
