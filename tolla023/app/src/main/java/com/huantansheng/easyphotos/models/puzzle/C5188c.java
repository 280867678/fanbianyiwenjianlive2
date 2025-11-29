package com.huantansheng.easyphotos.models.puzzle;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.c */
/* loaded from: classes.dex */
public class C5188c {

    /* renamed from: a */
    private static final float[] f20014a = new float[9];

    /* renamed from: b */
    private static final Matrix f20015b = new Matrix();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float[] m9198a(C5191e c5191e) {
        if (c5191e == null) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        Matrix matrix = f20015b;
        matrix.reset();
        matrix.setRotate(-c5191e.m9161p());
        float[] m9164m = c5191e.m9164m();
        float[] copyOf = Arrays.copyOf(m9164m, m9164m.length);
        float[] m9194e = m9194e(c5191e.m9167j().mo9111f());
        matrix.mapPoints(copyOf);
        matrix.mapPoints(m9194e);
        RectF m9188k = m9188k(copyOf);
        RectF m9188k2 = m9188k(m9194e);
        float f = m9188k.left - m9188k2.left;
        float f2 = m9188k.top - m9188k2.top;
        float f3 = m9188k.right - m9188k2.right;
        float f4 = m9188k.bottom - m9188k2.bottom;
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
        matrix.setRotate(c5191e.m9161p());
        matrix.mapPoints(fArr);
        return fArr;
    }

    /* renamed from: b */
    private static Matrix m9197b(AbstractC5185a abstractC5185a, int i, int i2, float f) {
        RectF mo9111f = abstractC5185a.mo9111f();
        Matrix matrix = new Matrix();
        matrix.postTranslate(mo9111f.centerX() - (i / 2), mo9111f.centerY() - (i2 / 2));
        float f2 = i;
        float f3 = i2;
        float height = mo9111f.height() * f2 > mo9111f.width() * f3 ? (mo9111f.height() + f) / f3 : (mo9111f.width() + f) / f2;
        matrix.postScale(height, height, mo9111f.centerX(), mo9111f.centerY());
        return matrix;
    }

    /* renamed from: c */
    public static Matrix m9196c(AbstractC5185a abstractC5185a, Drawable drawable, float f) {
        return m9197b(abstractC5185a, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f);
    }

    /* renamed from: d */
    public static Matrix m9195d(C5191e c5191e, float f) {
        return m9196c(c5191e.m9167j(), c5191e.m9163n(), f);
    }

    /* renamed from: e */
    public static float[] m9194e(RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        return new float[]{f, f2, f3, f2, f3, f4, f, f4};
    }

    /* renamed from: f */
    public static float m9193f(Matrix matrix) {
        return (float) (-(Math.atan2(m9191h(matrix, 1), m9191h(matrix, 0)) * 57.29577951308232d));
    }

    /* renamed from: g */
    public static float m9192g(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m9191h(matrix, 0), 2.0d) + Math.pow(m9191h(matrix, 3), 2.0d));
    }

    /* renamed from: h */
    public static float m9191h(Matrix matrix, int i) {
        float[] fArr = f20014a;
        matrix.getValues(fArr);
        return fArr[i];
    }

    /* renamed from: i */
    public static float m9190i(C5191e c5191e) {
        if (c5191e != null) {
            Matrix matrix = f20015b;
            matrix.reset();
            matrix.setRotate(-c5191e.m9161p());
            float[] m9194e = m9194e(c5191e.m9167j().mo9111f());
            matrix.mapPoints(m9194e);
            RectF m9188k = m9188k(m9194e);
            return Math.max(m9188k.width() / c5191e.m9159r(), m9188k.height() / c5191e.m9162o());
        }
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static boolean m9189j(C5191e c5191e, float f) {
        Matrix matrix = f20015b;
        matrix.reset();
        matrix.setRotate(-f);
        float[] fArr = new float[8];
        float[] fArr2 = new float[8];
        matrix.mapPoints(fArr, c5191e.m9164m());
        matrix.mapPoints(fArr2, m9194e(c5191e.m9167j().mo9111f()));
        return m9188k(fArr).contains(m9188k(fArr2));
    }

    /* renamed from: k */
    public static RectF m9188k(float[] fArr) {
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
