package android.support.p014d;

import android.graphics.Matrix;
import android.support.p014d.C0088j;
import android.view.View;
import android.view.ViewParent;

/* renamed from: android.support.d.ah */
/* loaded from: classes.dex */
class ViewUtilsBase {
    /* renamed from: a */
    public void mo25788a(View view, float f) {
        Float f2 = (Float) view.getTag(C0088j.C0089a.save_non_transition_alpha);
        if (f2 != null) {
            view.setAlpha(f2.floatValue() * f);
        } else {
            view.setAlpha(f);
        }
    }

    /* renamed from: a */
    public float mo25789a(View view) {
        Float f = (Float) view.getTag(C0088j.C0089a.save_non_transition_alpha);
        if (f != null) {
            return view.getAlpha() / f.floatValue();
        }
        return view.getAlpha();
    }

    /* renamed from: b */
    public void mo25785b(View view) {
        if (view.getTag(C0088j.C0089a.save_non_transition_alpha) == null) {
            view.setTag(C0088j.C0089a.save_non_transition_alpha, Float.valueOf(view.getAlpha()));
        }
    }

    /* renamed from: c */
    public void mo25783c(View view) {
        if (view.getVisibility() == 0) {
            view.setTag(C0088j.C0089a.save_non_transition_alpha, null);
        }
    }

    /* renamed from: a */
    public void mo25786a(View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            mo25786a(view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (!matrix2.isIdentity()) {
            matrix.preConcat(matrix2);
        }
    }

    /* renamed from: b */
    public void mo25784b(View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            mo25784b(view2, matrix);
            matrix.postTranslate(view2.getScrollX(), view2.getScrollY());
        }
        matrix.postTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (!matrix2.isIdentity()) {
            Matrix matrix3 = new Matrix();
            if (matrix2.invert(matrix3)) {
                matrix.postConcat(matrix3);
            }
        }
    }

    /* renamed from: a */
    public void mo25787a(View view, int i, int i2, int i3, int i4) {
        view.setLeft(i);
        view.setTop(i2);
        view.setRight(i3);
        view.setBottom(i4);
    }
}
