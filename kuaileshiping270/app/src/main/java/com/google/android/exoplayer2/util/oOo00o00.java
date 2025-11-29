package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* loaded from: classes3.dex */
public final class oOo00o00 {
    public static final ThreadLocal<PathMeasure> OooO00o = new OooO00o();
    public static final ThreadLocal<Path> OooO0O0 = new OooO0O0();
    public static final ThreadLocal<Path> OooO0OO = new OooO0OO();
    public static final ThreadLocal<float[]> OooO0Oo = new OooO0o();
    public static final float OooO0o0 = (float) (Math.sqrt(2.0d) / 2.0d);
    public static float OooO0o = -1.0f;

    /* loaded from: classes3.dex */
    public class OooO00o extends ThreadLocal<PathMeasure> {
        /* renamed from: OooO00o */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 extends ThreadLocal<Path> {
        /* renamed from: OooO00o */
        public Path initialValue() {
            return new Path();
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0OO extends ThreadLocal<Path> {
        /* renamed from: OooO00o */
        public Path initialValue() {
            return new Path();
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0o extends ThreadLocal<float[]> {
        /* renamed from: OooO00o */
        public float[] initialValue() {
            return new float[4];
        }
    }

    public static int OooO(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (527 * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    public static void OooO00o(Path path, float f, float f2, float f3) {
        o000OO0O.OooO00o("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = OooO00o.get();
        Path path2 = OooO0O0.get();
        Path path3 = OooO0OO.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            o000OO0O.OooO0O0("applyTrimPathIfNeeded");
        } else if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            o000OO0O.OooO0O0("applyTrimPathIfNeeded");
        } else {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float min = Math.min(f4, f5) + f6;
            float max = Math.max(f4, f5) + f6;
            if (min >= length && max >= length) {
                min = oO0oO000.OooO0oO(min, length);
                max = oO0oO000.OooO0oO(max, length);
            }
            if (min < 0.0f) {
                min = oO0oO000.OooO0oO(min, length);
            }
            if (max < 0.0f) {
                max = oO0oO000.OooO0oO(max, length);
            }
            int i = (min > max ? 1 : (min == max ? 0 : -1));
            if (i == 0) {
                path.reset();
                o000OO0O.OooO0O0("applyTrimPathIfNeeded");
                return;
            }
            if (i >= 0) {
                min -= length;
            }
            path2.reset();
            pathMeasure.getSegment(min, max, path2, true);
            if (max > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, max % length, path3, true);
                path2.addPath(path3);
            } else if (min < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(min + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
            o000OO0O.OooO0O0("applyTrimPathIfNeeded");
        }
    }

    public static void OooO0O0(Path path, @Nullable o00OOO0 o00ooo0) {
        if (o00ooo0 != null && !o00ooo0.OooOO0()) {
            OooO00o(path, ((o00OOOOo) o00ooo0.OooO0oo()).OooOOOo() / 100.0f, ((o00OOOOo) o00ooo0.OooO0o0()).OooOOOo() / 100.0f, ((o00OOOOo) o00ooo0.OooO0oO()).OooOOOo() / 360.0f);
        }
    }

    public static void OooO0OO(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static Path OooO0Oo(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF.x;
            float f2 = pointF2.x;
            float f3 = pointF2.y;
            path.cubicTo(pointF3.x + f, pointF.y + pointF3.y, f2 + pointF4.x, f3 + pointF4.y, f2, f3);
        }
        return path;
    }

    public static float OooO0o(Context context) {
        if (Build.VERSION.SDK_INT >= 17) {
            return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        return Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static float OooO0o0() {
        if (OooO0o == -1.0f) {
            OooO0o = Resources.getSystem().getDisplayMetrics().density;
        }
        return OooO0o;
    }

    public static float OooO0oO(Matrix matrix) {
        float[] fArr = OooO0Oo.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = OooO0o0;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static boolean OooO0oo(Matrix matrix) {
        float[] fArr = OooO0Oo.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static boolean OooOO0(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    public static boolean OooOO0O(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    public static Bitmap OooOO0o(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return createScaledBitmap;
    }

    public static void OooOOO(Canvas canvas, RectF rectF, Paint paint, int i) {
        o000OO0O.OooO00o("Utils#saveLayer");
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        o000OO0O.OooO0O0("Utils#saveLayer");
    }

    public static void OooOOO0(Canvas canvas, RectF rectF, Paint paint) {
        OooOOO(canvas, rectF, paint, 31);
    }
}
