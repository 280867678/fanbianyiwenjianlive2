package d.b.a.q.r.c;

import a.b.a.g0;
import a.b.a.w0;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import com.yalantis.ucrop.view.CropImageView;
import d.b.a.q.p.z.e;
import d.b.a.w.j;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: TransformationUtils.java */
/* loaded from: classes.dex */
public final class y {
    public static final int PAINT_FLAGS = 6;

    /* renamed from: a  reason: collision with root package name */
    private static final String f7010a = "TransformationUtils";

    /* renamed from: c  reason: collision with root package name */
    private static final int f7012c = 7;

    /* renamed from: e  reason: collision with root package name */
    private static final Paint f7014e;

    /* renamed from: g  reason: collision with root package name */
    private static final Lock f7016g;

    /* renamed from: b  reason: collision with root package name */
    private static final Paint f7011b = new Paint(6);

    /* renamed from: d  reason: collision with root package name */
    private static final Paint f7013d = new Paint(7);

    /* renamed from: f  reason: collision with root package name */
    private static final Set<String> f7015f = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));

    /* compiled from: TransformationUtils.java */
    /* loaded from: classes.dex */
    private static final class a implements Lock {
        a() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
        }

        @Override // java.util.concurrent.locks.Lock
        @g0
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j2, @g0 TimeUnit timeUnit) throws InterruptedException {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }
    }

    static {
        f7016g = f7015f.contains(Build.MODEL) ? new ReentrantLock() : new a();
        f7014e = new Paint(7);
        f7014e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    private y() {
    }

    public static int a(int i2) {
        switch (i2) {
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

    public static Lock a() {
        return f7016g;
    }

    public static Bitmap b(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3) {
        if (bitmap.getWidth() > i2 || bitmap.getHeight() > i3) {
            if (Log.isLoggable(f7010a, 2)) {
                Log.v(f7010a, "requested target size too big for input, fit centering instead");
            }
            return d(eVar, bitmap, i2, i3);
        }
        if (Log.isLoggable(f7010a, 2)) {
            Log.v(f7010a, "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    public static boolean b(int i2) {
        switch (i2) {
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

    /* JADX WARN: Finally extract failed */
    public static Bitmap c(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3) {
        int min = Math.min(i2, i3);
        float f2 = min;
        float f3 = f2 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float max = Math.max(f2 / width, f2 / height);
        float f4 = width * max;
        float f5 = max * height;
        float f6 = (f2 - f4) / 2.0f;
        float f7 = (f2 - f5) / 2.0f;
        RectF rectF = new RectF(f6, f7, f4 + f6, f5 + f7);
        Bitmap a2 = a(eVar, bitmap);
        Bitmap a3 = eVar.a(min, min, a(bitmap));
        a3.setHasAlpha(true);
        f7016g.lock();
        try {
            Canvas canvas = new Canvas(a3);
            canvas.drawCircle(f3, f3, f3, f7013d);
            canvas.drawBitmap(a2, (Rect) null, rectF, f7014e);
            a(canvas);
            f7016g.unlock();
            if (!a2.equals(bitmap)) {
                eVar.a(a2);
            }
            return a3;
        } catch (Throwable th) {
            f7016g.unlock();
            throw th;
        }
    }

    public static Bitmap d(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3) {
        if (bitmap.getWidth() == i2 && bitmap.getHeight() == i3) {
            if (Log.isLoggable(f7010a, 2)) {
                Log.v(f7010a, "requested target size matches input, returning input");
            }
            return bitmap;
        }
        float min = Math.min(i2 / bitmap.getWidth(), i3 / bitmap.getHeight());
        int round = Math.round(bitmap.getWidth() * min);
        int round2 = Math.round(bitmap.getHeight() * min);
        if (bitmap.getWidth() == round && bitmap.getHeight() == round2) {
            if (Log.isLoggable(f7010a, 2)) {
                Log.v(f7010a, "adjusted target size matches input, returning input");
            }
            return bitmap;
        }
        Bitmap a2 = eVar.a((int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), b(bitmap));
        a(bitmap, a2);
        if (Log.isLoggable(f7010a, 2)) {
            Log.v(f7010a, "request: " + i2 + "x" + i3);
            Log.v(f7010a, "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
            Log.v(f7010a, "toReuse: " + a2.getWidth() + "x" + a2.getHeight());
            StringBuilder sb = new StringBuilder();
            sb.append("minPct:   ");
            sb.append(min);
            Log.v(f7010a, sb.toString());
        }
        Matrix matrix = new Matrix();
        matrix.setScale(min, min);
        a(bitmap, a2, matrix);
        return a2;
    }

    public static Bitmap a(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3) {
        float f2;
        float f3;
        if (bitmap.getWidth() == i2 && bitmap.getHeight() == i3) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth() * i3;
        int height = bitmap.getHeight() * i2;
        float f4 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (width > height) {
            f3 = i3 / bitmap.getHeight();
            f2 = (i2 - (bitmap.getWidth() * f3)) * 0.5f;
        } else {
            f3 = i2 / bitmap.getWidth();
            f4 = (i3 - (bitmap.getHeight() * f3)) * 0.5f;
            f2 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        matrix.setScale(f3, f3);
        matrix.postTranslate((int) (f2 + 0.5f), (int) (f4 + 0.5f));
        Bitmap a2 = eVar.a(i2, i3, b(bitmap));
        a(bitmap, a2);
        a(bitmap, a2, matrix);
        return a2;
    }

    /* JADX WARN: Finally extract failed */
    public static Bitmap b(@g0 e eVar, @g0 Bitmap bitmap, int i2) {
        j.a(i2 > 0, "roundingRadius must be greater than 0.");
        Bitmap.Config a2 = a(bitmap);
        Bitmap a3 = a(eVar, bitmap);
        Bitmap a4 = eVar.a(a3.getWidth(), a3.getHeight(), a2);
        a4.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(a3, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, a4.getWidth(), a4.getHeight());
        f7016g.lock();
        try {
            Canvas canvas = new Canvas(a4);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f2 = i2;
            canvas.drawRoundRect(rectF, f2, f2, paint);
            a(canvas);
            f7016g.unlock();
            if (!a3.equals(bitmap)) {
                eVar.a(a3);
            }
            return a4;
        } catch (Throwable th) {
            f7016g.unlock();
            throw th;
        }
    }

    public static void a(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }

    public static Bitmap a(@g0 Bitmap bitmap, int i2) {
        if (i2 == 0) {
            return bitmap;
        }
        try {
            Matrix matrix = new Matrix();
            matrix.setRotate(i2);
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Exception e2) {
            if (!Log.isLoggable(f7010a, 6)) {
                return bitmap;
            }
            Log.e(f7010a, "Exception when trying to orient image", e2);
            return bitmap;
        }
    }

    public static Bitmap a(@g0 e eVar, @g0 Bitmap bitmap, int i2) {
        if (!b(i2)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        a(i2, matrix);
        RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap a2 = eVar.a(Math.round(rectF.width()), Math.round(rectF.height()), b(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        a(bitmap, a2, matrix);
        return a2;
    }

    @g0
    private static Bitmap.Config b(@g0 Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    private static Bitmap a(@g0 e eVar, @g0 Bitmap bitmap) {
        Bitmap.Config a2 = a(bitmap);
        if (a2.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap a3 = eVar.a(bitmap.getWidth(), bitmap.getHeight(), a2);
        new Canvas(a3).drawBitmap(bitmap, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (Paint) null);
        return a3;
    }

    @g0
    private static Bitmap.Config a(@g0 Bitmap bitmap) {
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            return Bitmap.Config.ARGB_8888;
        }
        return Bitmap.Config.RGBA_F16;
    }

    @Deprecated
    public static Bitmap a(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3, int i4) {
        return b(eVar, bitmap, i4);
    }

    private static void a(Canvas canvas) {
        canvas.setBitmap(null);
    }

    private static void a(@g0 Bitmap bitmap, @g0 Bitmap bitmap2, Matrix matrix) {
        f7016g.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f7011b);
            a(canvas);
        } finally {
            f7016g.unlock();
        }
    }

    @w0
    static void a(int i2, Matrix matrix) {
        switch (i2) {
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
}
