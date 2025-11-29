package com.tencent.liteav.p379j;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.liteav.basic.log.TXCLog;

/* renamed from: com.tencent.liteav.j.a */
/* loaded from: classes5.dex */
public class C12779a {
    /* renamed from: a */
    public static long m28448a(int i) {
        switch (i) {
            case 1:
            case 2:
            default:
                return 1000L;
            case 3:
            case 6:
                return 1500L;
            case 4:
            case 5:
                return 100L;
        }
    }

    /* renamed from: b */
    public static long m28445b(int i) {
        switch (i) {
            case 1:
            case 2:
            default:
                return 500L;
            case 3:
                return 1000L;
            case 4:
            case 5:
                return 2500L;
            case 6:
                return 1500L;
        }
    }

    /* renamed from: a */
    public static Bitmap m28449a(float f, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (!(createBitmap == bitmap || bitmap == null || bitmap.isRecycled())) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m28446a(Bitmap bitmap, int i) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAlpha(i);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRect(rectF, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    /* renamed from: a */
    public static float m28447a(int i, long j) {
        long a = m28448a(i);
        long b = m28445b(i);
        long j2 = a + b;
        long j3 = j - ((j / j2) * j2);
        if (j3 < 0 || j3 > a) {
            float f = ((float) (j3 - a)) / ((float) b);
            TXCLog.m29915i("BitmapUtil", "setBitmapsAndDisplayRatio, in motion status, cropOffsetRatio = " + f + ", remainTimeMs = " + j3);
            return f;
        }
        TXCLog.m29915i("BitmapUtil", "setBitmapsAndDisplayRatio, in stay status, cropOffsetRatio = 0, remainTimeMs = " + j3);
        return 0.0f;
    }

    /* renamed from: b */
    public static float m28444b(int i, long j) {
        long a = m28448a(i);
        long b = m28445b(i);
        long j2 = a + b;
        long j3 = j - ((j / j2) * j2);
        if (i != 3) {
            if (i != 4) {
                if (i == 5) {
                    if (j3 >= 0 && j3 <= a) {
                        return 1.1f;
                    }
                    if (j3 > a && j3 <= j2) {
                        return 1.1f - ((((float) (j3 - a)) * 0.1f) / ((float) b));
                    }
                }
            } else if ((j3 < 0 || j3 > a) && j3 > a && j3 < j2) {
                return ((((float) (j3 - a)) * 0.1f) / ((float) b)) + 1.0f;
            }
        } else if ((j3 < 0 || j3 > a) && j3 > a && j3 <= j2) {
            return 1.0f - (((float) (j3 - a)) / ((float) b));
        }
        return 1.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        if (r7 <= (r12 + (r14 * 0.8d))) goto L27;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static float m28443c(int r20, long r21) {
        /*
            r0 = r20
            long r1 = m28448a(r20)
            long r3 = m28445b(r20)
            long r5 = r1 + r3
            long r7 = r21 / r5
            long r7 = r7 * r5
            long r7 = r21 - r7
            r9 = 4
            r10 = 0
            r12 = 1065353216(0x3f800000, float:1.0)
            if (r0 == r9) goto L39
            r9 = 5
            if (r0 == r9) goto L39
            r9 = 6
            if (r0 == r9) goto L22
        L1f:
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L81
        L22:
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 < 0) goto L2b
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 > 0) goto L2b
            goto L83
        L2b:
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1f
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 > 0) goto L1f
            long r7 = r7 - r1
            float r0 = (float) r7
            float r1 = (float) r3
            float r0 = r0 / r1
            float r12 = r12 - r0
            goto L83
        L39:
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 < 0) goto L54
            double r9 = (double) r7
            double r12 = (double) r1
            double r14 = (double) r3
            java.lang.Double.isNaN(r14)
            r16 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            double r18 = r14 * r16
            java.lang.Double.isNaN(r12)
            double r12 = r12 + r18
            int r0 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r0 > 0) goto L54
            goto L81
        L54:
            double r9 = (double) r7
            double r11 = (double) r1
            double r13 = (double) r3
            java.lang.Double.isNaN(r13)
            r15 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            double r13 = r13 * r15
            java.lang.Double.isNaN(r11)
            double r11 = r11 + r13
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 <= 0) goto L1f
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 > 0) goto L1f
            long r7 = r7 - r1
            float r0 = (float) r7
            float r1 = (float) r3
            r2 = 1061997773(0x3f4ccccd, float:0.8)
            float r2 = r2 * r1
            float r0 = r0 - r2
            r2 = 1045220557(0x3e4ccccd, float:0.2)
            float r1 = r1 * r2
            float r0 = r0 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r12 = r1 - r0
            goto L83
        L81:
            r12 = 1065353216(0x3f800000, float:1.0)
        L83:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.p379j.C12779a.m28443c(int, long):float");
    }

    /* renamed from: d */
    public static int m28442d(int i, long j) {
        long a = m28448a(i);
        long b = m28445b(i);
        long j2 = a + b;
        long j3 = j - ((j / j2) * j2);
        if (i != 3) {
            return 0;
        }
        if ((j3 <= 0 || j3 > a) && j3 > a && j3 <= j2) {
            return (int) ((((float) (j3 - a)) / ((float) b)) * 360.0f);
        }
        return 0;
    }
}
