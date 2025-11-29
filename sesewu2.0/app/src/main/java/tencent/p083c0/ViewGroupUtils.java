package tencent.p083c0;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewParent;

/* renamed from: tencent.c0.b */
/* loaded from: classes.dex */
public class ViewGroupUtils {

    /* renamed from: a */
    public static final ThreadLocal<Matrix> f6409a = new ThreadLocal<>();

    /* renamed from: b */
    public static final ThreadLocal<RectF> f6410b = new ThreadLocal<>();

    /* renamed from: a */
    public static void m9561a(ViewParent viewParent, View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            m9561a(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!view.getMatrix().isIdentity()) {
            matrix.preConcat(view.getMatrix());
        }
    }
}
