package androidx.coordinatorlayout.widget;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.coordinatorlayout.widget.b */
/* loaded from: classes.dex */
public class ViewGroupUtils {

    /* renamed from: a */
    private static final ThreadLocal<Matrix> f4054a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<RectF> f4055b = new ThreadLocal<>();

    /* renamed from: a */
    static void m40348a(ViewGroup viewGroup, View view, Rect rect) {
        Matrix matrix = f4054a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f4054a.set(matrix);
        } else {
            matrix.reset();
        }
        m40347a(viewGroup, view, matrix);
        RectF rectF = f4055b.get();
        if (rectF == null) {
            rectF = new RectF();
            f4055b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: b */
    public static void m40346b(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m40348a(viewGroup, view, rect);
    }

    /* renamed from: a */
    private static void m40347a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m40347a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }

    private ViewGroupUtils() {
    }
}
