package com.huantansheng.easyphotos.models.puzzle;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.c */
/* loaded from: classes.dex */
public class C5115c {

    /* renamed from: a */
    private static final float[] f19841a = new float[9];

    /* renamed from: b */
    private static final Matrix f19842b = new Matrix();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float[] m8288a(C5118e c5118e) {
        if (c5118e == null) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        Matrix matrix = f19842b;
        matrix.reset();
        matrix.setRotate(-c5118e.m8251p());
        float[] m8254m = c5118e.m8254m();
        float[] copyOf = Arrays.copyOf(m8254m, m8254m.length);
        float[] m8284e = m8284e(c5118e.m8257j().mo8201f());
        matrix.mapPoints(copyOf);
        matrix.mapPoints(m8284e);
        RectF m8278k = m8278k(copyOf);
        RectF m8278k2 = m8278k(m8284e);
        float f = m8278k.left - m8278k2.left;
        float f2 = m8278k.top - m8278k2.top;
        float f3 = m8278k.right - m8278k2.right;
        float f4 = m8278k.bottom - m8278k2.bottom;
        float[] fArr = new float[4];
        if (f <= 0.0f) {
            f = 0.0f;
        }
        fArr[0] = f;
        if (f2 <= 0.0f) {
            f2 = 0.0f;
        }
        fArr[1] = f2;
        if (f3 >= 0.0f) {
            f3 = 0.0f;
        }
        fArr[2] = f3;
        if (f4 >= 0.0f) {
            f4 = 0.0f;
        }
        fArr[3] = f4;
        matrix.reset();
        matrix.setRotate(c5118e.m8251p());
        matrix.mapPoints(fArr);
        return fArr;
    }

    /* renamed from: b */
    private static Matrix m8287b(AbstractC5112a abstractC5112a, int i, int i2, float f) {
        RectF mo8201f = abstractC5112a.mo8201f();
        Matrix matrix = new Matrix();
        matrix.postTranslate(mo8201f.centerX() - (i / 2), mo8201f.centerY() - (i2 / 2));
        float f2 = i;
        float f3 = i2;
        float height = mo8201f.height() * f2 > mo8201f.width() * f3 ? (mo8201f.height() + f) / f3 : (mo8201f.width() + f) / f2;
        matrix.postScale(height, height, mo8201f.centerX(), mo8201f.centerY());
        return matrix;
    }

    /* renamed from: c */
    public static Matrix m8286c(AbstractC5112a abstractC5112a, Drawable drawable, float f) {
        return m8287b(abstractC5112a, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f);
    }

    /* renamed from: d */
    public static Matrix m8285d(C5118e c5118e, float f) {
        return m8286c(c5118e.m8257j(), c5118e.m8253n(), f);
    }

    /* renamed from: e */
    public static float[] m8284e(RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        return new float[]{f, f2, f3, f2, f3, f4, f, f4};
    }

    /* renamed from: f */
    public static float m8283f(Matrix matrix) {
        return (float) (-(Math.atan2(m8281h(matrix, 1), m8281h(matrix, 0)) * 57.29577951308232d));
    }

    /* renamed from: g */
    public static float m8282g(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m8281h(matrix, 0), 2.0d) + Math.pow(m8281h(matrix, 3), 2.0d));
    }

    /* renamed from: h */
    public static float m8281h(Matrix matrix, int i) {
        float[] fArr = f19841a;
        matrix.getValues(fArr);
        return fArr[i];
    }

    /* renamed from: i */
    public static float m8280i(C5118e c5118e) {
        if (c5118e != null) {
            Matrix matrix = f19842b;
            matrix.reset();
            matrix.setRotate(-c5118e.m8251p());
            float[] m8284e = m8284e(c5118e.m8257j().mo8201f());
            matrix.mapPoints(m8284e);
            RectF m8278k = m8278k(m8284e);
            return Math.max(m8278k.width() / c5118e.m8249r(), m8278k.height() / c5118e.m8252o());
        }
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static boolean m8279j(C5118e c5118e, float f) {
        Matrix matrix = f19842b;
        matrix.reset();
        matrix.setRotate(-f);
        float[] fArr = new float[8];
        float[] fArr2 = new float[8];
        matrix.mapPoints(fArr, c5118e.m8254m());
        matrix.mapPoints(fArr2, m8284e(c5118e.m8257j().mo8201f()));
        return m8278k(fArr).contains(m8278k(fArr2));
    }

    /* renamed from: k */
    public static RectF m8278k(float[] fArr) {
        RectF rectF = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        for (int i = 1; i < fArr.length; i += 2) {
            float round = Math.round(fArr[i - 1] * 10.0f) / 10.0f;
            float round2 = Math.round(fArr[i] * 10.0f) / 10.0f;
            float f = rectF.left;
            if (round < f) {
                f = round;
            }
            rectF.left = f;
            float f2 = rectF.top;
            if (round2 < f2) {
                f2 = round2;
            }
            rectF.top = f2;
            float f3 = rectF.right;
            if (round <= f3) {
                round = f3;
            }
            rectF.right = round;
            float f4 = rectF.bottom;
            if (round2 <= f4) {
                round2 = f4;
            }
            rectF.bottom = round2;
        }
        rectF.sort();
        return rectF;
    }
}
