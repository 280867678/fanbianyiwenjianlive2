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
    private static final ThreadLocal<Matrix> f22457a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<RectF> f22458b = new ThreadLocal<>();

    /* renamed from: a */
    public static void m14699a(ViewGroup viewGroup, View view, Rect rect) {
        Matrix matrix = f22457a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f22457a.set(matrix);
        } else {
            matrix.reset();
        }
        m14698a(viewGroup, view, matrix);
        RectF rectF = f22458b.get();
        if (rectF == null) {
            rectF = new RectF();
            f22458b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: b */
    public static void m14697b(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m14699a(viewGroup, view, rect);
    }

    /* renamed from: a */
    private static void m14698a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m14698a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }
}
