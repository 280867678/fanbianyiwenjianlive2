package com;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: ۖۖۢۢۖۖۢۢۖۢۖۖۢۖۖۢۖۖۖۖۢۢۢۢۢۖۢۖۖۖ */
/* renamed from: com.nd */
/* loaded from: classes6.dex */
public class C8543nd {

    /* renamed from: a */
    public static final ThreadLocal<Matrix> f27585a = new ThreadLocal<>();

    /* renamed from: b */
    public static final ThreadLocal<RectF> f27586b = new ThreadLocal<>();

    /* renamed from: a */
    public static void m42165a(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        Matrix matrix = f27585a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f27585a.set(matrix);
        } else {
            matrix.reset();
        }
        m42164a(viewGroup, view, matrix);
        RectF rectF = f27586b.get();
        if (rectF == null) {
            rectF = new RectF();
            f27586b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: a */
    public static void m42164a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m42164a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }
}
