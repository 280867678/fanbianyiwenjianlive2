package com.huantansheng.easyphotos.models.puzzle;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.c */
/* loaded from: classes.dex */
public class C5090c {

    /* renamed from: a */
    private static final float[] f19828a = new float[9];

    /* renamed from: b */
    private static final Matrix f19829b = new Matrix();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float[] m22854a(C5093e c5093e) {
        if (c5093e == null) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        Matrix matrix = f19829b;
        matrix.reset();
        matrix.setRotate(-c5093e.mo18603p());
        float[] mo18600m = c5093e.mo18600m();
        float[] copyOf = Arrays.copyOf(mo18600m, mo18600m.length);
        float[] m22858e = m22858e(c5093e.mo18599j().mo18545f());
        matrix.mapPoints(copyOf);
        matrix.mapPoints(m22858e);
        RectF m22864k = m22864k(copyOf);
        RectF m22864k2 = m22864k(m22858e);
        float f = m22864k.left - m22864k2.left;
        float f2 = m22864k.top - m22864k2.top;
        float f3 = m22864k.right - m22864k2.right;
        float f4 = m22864k.bottom - m22864k2.bottom;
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
        matrix.setRotate(c5093e.mo18603p());
        matrix.mapPoints(fArr);
        return fArr;
    }

    /* renamed from: b */
    private static Matrix m22855b(AbstractC5087a abstractC5087a, int i, int i2, float f) {
        RectF mo18545f = abstractC5087a.mo18545f();
        Matrix matrix = new Matrix();
        matrix.postTranslate(mo18545f.centerX() - (i / 2), mo18545f.centerY() - (i2 / 2));
        float f2 = i;
        float f3 = i2;
        float height = mo18545f.height() * f2 > mo18545f.width() * f3 ? (mo18545f.height() + f) / f3 : (mo18545f.width() + f) / f2;
        matrix.postScale(height, height, mo18545f.centerX(), mo18545f.centerY());
        return matrix;
    }

    /* renamed from: c */
    public static Matrix m22856c(AbstractC5087a abstractC5087a, Drawable drawable, float f) {
        return m22855b(abstractC5087a, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f);
    }

    /* renamed from: d */
    public static Matrix m22857d(C5093e c5093e, float f) {
        return m22856c(c5093e.mo18599j(), c5093e.mo18601n(), f);
    }

    /* renamed from: e */
    public static float[] m22858e(RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        return new float[]{f, f2, f3, f2, f3, f4, f, f4};
    }

    /* renamed from: f */
    public static float m22859f(Matrix matrix) {
        return (float) (-(Math.atan2(m22861h(matrix, 1), m22861h(matrix, 0)) * 57.29577951308232d));
    }

    /* renamed from: g */
    public static float m22860g(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m22861h(matrix, 0), 2.0d) + Math.pow(m22861h(matrix, 3), 2.0d));
    }

    /* renamed from: h */
    public static float m22861h(Matrix matrix, int i) {
        float[] fArr = f19828a;
        matrix.getValues(fArr);
        return fArr[i];
    }

    /* renamed from: i */
    public static float m22862i(C5093e c5093e) {
        if (c5093e != null) {
            Matrix matrix = f19829b;
            matrix.reset();
            matrix.setRotate(-c5093e.mo18603p());
            float[] m22858e = m22858e(c5093e.mo18599j().mo18545f());
            matrix.mapPoints(m22858e);
            RectF m22864k = m22864k(m22858e);
            return Math.max(m22864k.width() / c5093e.mo18604r(), m22864k.height() / c5093e.mo18602o());
        }
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static boolean m22863j(C5093e c5093e, float f) {
        Matrix matrix = f19829b;
        matrix.reset();
        matrix.setRotate(-f);
        float[] fArr = new float[8];
        float[] fArr2 = new float[8];
        matrix.mapPoints(fArr, c5093e.mo18600m());
        matrix.mapPoints(fArr2, m22858e(c5093e.mo18599j().mo18545f()));
        return m22864k(fArr).contains(m22864k(fArr2));
    }

    /* renamed from: k */
    public static RectF m22864k(float[] fArr) {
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
