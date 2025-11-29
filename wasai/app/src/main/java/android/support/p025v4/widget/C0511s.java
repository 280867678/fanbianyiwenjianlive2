package android.support.p025v4.widget;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: ViewGroupUtils.java */
/* renamed from: android.support.v4.widget.s */
/* loaded from: classes.dex */
public class C0511s {

    /* renamed from: a */
    private static final ThreadLocal<Matrix> f2647a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<RectF> f2648b = new ThreadLocal<>();

    /* renamed from: a */
    static void m23392a(ViewGroup viewGroup, View view, Rect rect) {
        Matrix matrix = f2647a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f2647a.set(matrix);
        } else {
            matrix.reset();
        }
        m23391a(viewGroup, view, matrix);
        RectF rectF = f2648b.get();
        if (rectF == null) {
            rectF = new RectF();
            f2648b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: b */
    public static void m23390b(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m23392a(viewGroup, view, rect);
    }

    /* renamed from: a */
    private static void m23391a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m23391a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }
}
