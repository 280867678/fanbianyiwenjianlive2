package androidx.coordinatorlayout.widget;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes.dex */
public class ViewGroupUtils {

    /* renamed from: a */
    public static final ThreadLocal<Matrix> f2961a = new ThreadLocal<>();

    /* renamed from: b */
    public static final ThreadLocal<RectF> f2962b = new ThreadLocal<>();

    /* renamed from: a */
    public static void m40354a(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m40352b(viewGroup, view, rect);
    }

    /* renamed from: b */
    public static void m40352b(ViewGroup viewGroup, View view, Rect rect) {
        Matrix matrix = f2961a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f2961a.set(matrix);
        } else {
            matrix.reset();
        }
        m40353a(viewGroup, view, matrix);
        RectF rectF = f2962b.get();
        if (rectF == null) {
            rectF = new RectF();
            f2962b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: a */
    public static void m40353a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m40353a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }
}
