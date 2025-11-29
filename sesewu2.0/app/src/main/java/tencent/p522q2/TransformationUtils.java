package tencent.p522q2;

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
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.q2.b0 */
/* loaded from: classes.dex */
public final class TransformationUtils {

    /* renamed from: a */
    public static final Paint f17562a = new Paint(6);

    /* renamed from: b */
    public static final Paint f17563b = new Paint(7);

    /* renamed from: c */
    public static final Paint f17564c;

    /* renamed from: d */
    public static final Set<String> f17565d;

    /* renamed from: e */
    public static final Lock f17566e;

    /* compiled from: TransformationUtils.java */
    /* renamed from: tencent.q2.b0$a  reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class locksLockC4427a implements Lock {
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
        f17565d = hashSet;
        f17566e = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new locksLockC4427a();
        Paint paint = new Paint(7);
        f17564c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: a */
    public static void m4783a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        Lock lock = f17566e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f17562a);
            canvas.setBitmap(null);
            lock.unlock();
        } catch (Throwable th) {
            f17566e.unlock();
            throw th;
        }
    }

    /* renamed from: b */
    public static Bitmap m4782b(BitmapPool dVar, Bitmap bitmap, int i, int i2) {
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
        Bitmap d = dVar.mo7527d((int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), m4779e(bitmap));
        d.setHasAlpha(bitmap.hasAlpha());
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "request: " + i + "x" + i2);
            Log.v("TransformationUtils", "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
            Log.v("TransformationUtils", "toReuse: " + d.getWidth() + "x" + d.getHeight());
            StringBuilder sb = new StringBuilder();
            sb.append("minPct:   ");
            sb.append(min);
            Log.v("TransformationUtils", sb.toString());
        }
        Matrix matrix = new Matrix();
        matrix.setScale(min, min);
        m4783a(bitmap, d, matrix);
        return d;
    }

    /* renamed from: c */
    public static Bitmap m4781c(BitmapPool dVar, Bitmap bitmap) {
        Bitmap.Config d = m4780d(bitmap);
        if (d.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap d2 = dVar.mo7527d(bitmap.getWidth(), bitmap.getHeight(), d);
        new Canvas(d2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return d2;
    }

    /* renamed from: d */
    public static Bitmap.Config m4780d(Bitmap bitmap) {
        if (Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            return Bitmap.Config.RGBA_F16;
        }
        return Bitmap.Config.ARGB_8888;
    }

    /* renamed from: e */
    public static Bitmap.Config m4779e(Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }
}
