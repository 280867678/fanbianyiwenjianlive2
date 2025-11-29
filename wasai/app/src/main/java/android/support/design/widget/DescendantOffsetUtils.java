package android.support.design.widget;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: android.support.design.widget.d */
/* loaded from: classes.dex */
public class DescendantOffsetUtils {

    /* renamed from: a */
    private static final ThreadLocal<Matrix> f1405a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<RectF> f1406b = new ThreadLocal<>();

    /* renamed from: a */
    public static void m25055a(ViewGroup viewGroup, View view, Rect rect) {
        Matrix matrix = f1405a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f1405a.set(matrix);
        } else {
            matrix.reset();
        }
        m25054a(viewGroup, view, matrix);
        RectF rectF = f1406b.get();
        if (rectF == null) {
            rectF = new RectF();
            f1406b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: b */
    public static void m25053b(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m25055a(viewGroup, view, rect);
    }

    /* renamed from: a */
    private static void m25054a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m25054a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }
}
