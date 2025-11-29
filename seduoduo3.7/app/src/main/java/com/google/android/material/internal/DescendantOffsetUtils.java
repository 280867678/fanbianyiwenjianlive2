package com.google.android.material.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class DescendantOffsetUtils {

    /* renamed from: a */
    public static final ThreadLocal<Matrix> f23015a = new ThreadLocal<>();

    /* renamed from: b */
    public static final ThreadLocal<RectF> f23016b = new ThreadLocal<>();

    /* renamed from: a */
    public static void m20590a(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m20588b(viewGroup, view, rect);
    }

    /* renamed from: b */
    public static void m20588b(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull Rect rect) {
        Matrix matrix = f23015a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f23015a.set(matrix);
        } else {
            matrix.reset();
        }
        m20589a(viewGroup, view, matrix);
        RectF rectF = f23016b.get();
        if (rectF == null) {
            rectF = new RectF();
            f23016b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: a */
    public static void m20589a(ViewParent viewParent, @NonNull View view, @NonNull Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m20589a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }
}
