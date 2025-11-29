package com.google.android.material.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.d */
/* loaded from: classes.dex */
public class DescendantOffsetUtils {

    /* renamed from: a */
    private static final ThreadLocal<Matrix> f24483a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<RectF> f24484b = new ThreadLocal<>();

    /* renamed from: a */
    public static void m17284a(ViewGroup viewGroup, View view, Rect rect) {
        Matrix matrix = f24483a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f24483a.set(matrix);
        } else {
            matrix.reset();
        }
        m17283a(viewGroup, view, matrix);
        RectF rectF = f24484b.get();
        if (rectF == null) {
            rectF = new RectF();
            f24484b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: b */
    public static void m17282b(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m17284a(viewGroup, view, rect);
    }

    /* renamed from: a */
    private static void m17283a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m17283a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }
}
