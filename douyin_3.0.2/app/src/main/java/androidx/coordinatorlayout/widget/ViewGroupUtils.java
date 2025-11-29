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
    private static final ThreadLocal<Matrix> f2726a = new ThreadLocal<>();

    /* renamed from: b */
    private static final ThreadLocal<RectF> f2727b = new ThreadLocal<>();

    /* renamed from: a */
    static void m36513a(ViewGroup viewGroup, View view, Rect rect) {
        Matrix matrix = f2726a.get();
        if (matrix == null) {
            matrix = new Matrix();
            f2726a.set(matrix);
        } else {
            matrix.reset();
        }
        m36512a(viewGroup, view, matrix);
        RectF rectF = f2727b.get();
        if (rectF == null) {
            rectF = new RectF();
            f2727b.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: b */
    public static void m36511b(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        m36513a(viewGroup, view, rect);
    }

    /* renamed from: a */
    private static void m36512a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m36512a(viewParent, view2, matrix);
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
