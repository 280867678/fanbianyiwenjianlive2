package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.bumptech.glide.load.q.d.a0 */
/* loaded from: classes.dex */
public final class C3831a0 {

    /* renamed from: a */
    private static final Paint f14713a = new Paint(6);

    /* renamed from: b */
    private static final Paint f14714b = new Paint(7);

    /* renamed from: c */
    private static final Paint f14715c;

    /* renamed from: d */
    private static final Set<String> f14716d;

    /* renamed from: e */
    private static final Lock f14717e;

    /* renamed from: com.bumptech.glide.load.q.d.a0$a  reason: invalid class name */
    /* loaded from: classes.dex */
    private static final class locksLockC3832a implements Lock {
        locksLockC3832a() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
        }

        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j, TimeUnit timeUnit) {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f14716d = hashSet;
        f14717e = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new locksLockC3832a();
        Paint paint = new Paint(7);
        f14715c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: a */
    private static void m14456a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        Lock lock = f14717e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f14713a);
            m14452e(canvas);
            lock.unlock();
        } catch (Throwable th) {
            f14717e.unlock();
            throw th;
        }
    }

    /* renamed from: b */
    public static Bitmap m14455b(AbstractC3632e abstractC3632e, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            f = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (f + 0.5f), (int) (height + 0.5f));
        Bitmap mo14780d = abstractC3632e.mo14780d(i, i2, m14446k(bitmap));
        m14442o(bitmap, mo14780d);
        m14456a(bitmap, mo14780d, matrix);
        return mo14780d;
    }

    /* renamed from: c */
    public static Bitmap m14454c(AbstractC3632e abstractC3632e, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return m14451f(abstractC3632e, bitmap, i, i2);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    /* renamed from: d */
    public static Bitmap m14453d(AbstractC3632e abstractC3632e, Bitmap bitmap, int i, int i2) {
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
        Bitmap m14450g = m14450g(abstractC3632e, bitmap);
        Bitmap mo14780d = abstractC3632e.mo14780d(min, min, m14449h(bitmap));
        mo14780d.setHasAlpha(true);
        Lock lock = f14717e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(mo14780d);
            canvas.drawCircle(f2, f2, f2, f14714b);
            canvas.drawBitmap(m14450g, (Rect) null, rectF, f14715c);
            m14452e(canvas);
            lock.unlock();
            if (!m14450g.equals(bitmap)) {
                abstractC3632e.mo14369c(m14450g);
            }
            return mo14780d;
        } catch (Throwable th) {
            f14717e.unlock();
            throw th;
        }
    }

    /* renamed from: e */
    private static void m14452e(Canvas canvas) {
        canvas.setBitmap(null);
    }

    /* renamed from: f */
    public static Bitmap m14451f(AbstractC3632e abstractC3632e, Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size matches input, returning input");
            }
            return bitmap;
        }
        float min = Math.min(i / bitmap.getWidth(), i2 / bitmap.getHeight());
        int round = Math.round(bitmap.getWidth() * min);
        int round2 = Math.round(bitmap.getHeight() * min);
        if (bitmap.getWidth() == round && bitmap.getHeight() == round2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "adjusted target size matches input, returning input");
            }
            return bitmap;
        }
        Bitmap mo14780d = abstractC3632e.mo14780d((int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), m14446k(bitmap));
        m14442o(bitmap, mo14780d);
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "request: " + i + "x" + i2);
            Log.v("TransformationUtils", "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
            Log.v("TransformationUtils", "toReuse: " + mo14780d.getWidth() + "x" + mo14780d.getHeight());
            StringBuilder sb = new StringBuilder();
            sb.append("minPct:   ");
            sb.append(min);
            Log.v("TransformationUtils", sb.toString());
        }
        Matrix matrix = new Matrix();
        matrix.setScale(min, min);
        m14456a(bitmap, mo14780d, matrix);
        return mo14780d;
    }

    /* renamed from: g */
    private static Bitmap m14450g(AbstractC3632e abstractC3632e, Bitmap bitmap) {
        Bitmap.Config m14449h = m14449h(bitmap);
        if (m14449h.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap mo14780d = abstractC3632e.mo14780d(bitmap.getWidth(), bitmap.getHeight(), m14449h);
        new Canvas(mo14780d).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return mo14780d;
    }

    /* renamed from: h */
    private static Bitmap.Config m14449h(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
    }

    /* renamed from: i */
    public static Lock m14448i() {
        return f14717e;
    }

    /* renamed from: j */
    public static int m14447j(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return SubsamplingScaleImageView.ORIENTATION_270;
            default:
                return 0;
        }
    }

    /* renamed from: k */
    private static Bitmap.Config m14446k(Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: l */
    static void m14445l(int i, Matrix matrix) {
        switch (i) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                return;
            case 3:
                matrix.setRotate(180.0f);
                return;
            case 4:
                matrix.setRotate(180.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                return;
            case 7:
                matrix.setRotate(-90.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                return;
            default:
                return;
        }
        matrix.postScale(-1.0f, 1.0f);
    }

    /* renamed from: m */
    public static boolean m14444m(int i) {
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

    /* renamed from: n */
    public static Bitmap m14443n(AbstractC3632e abstractC3632e, Bitmap bitmap, int i) {
        if (!m14444m(i)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m14445l(i, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap mo14780d = abstractC3632e.mo14780d(Math.round(rectF.width()), Math.round(rectF.height()), m14446k(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        mo14780d.setHasAlpha(bitmap.hasAlpha());
        m14456a(bitmap, mo14780d, matrix);
        return mo14780d;
    }

    /* renamed from: o */
    public static void m14442o(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }
}
