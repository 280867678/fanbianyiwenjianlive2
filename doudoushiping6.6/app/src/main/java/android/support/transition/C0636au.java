package android.support.transition;

import android.graphics.Matrix;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.view.View;
import android.view.ViewParent;

@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.au */
/* loaded from: classes3.dex */
class C0636au implements AbstractC0641az {

    /* renamed from: a */
    private float[] f2679a;

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: a */
    public AbstractC0632as mo70591a(@AbstractC0208af View view) {
        return ViewOverlayApi14.m70691d(view);
    }

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: b */
    public AbstractC0647bd mo70587b(@AbstractC0208af View view) {
        return new C0645bb(view.getWindowToken());
    }

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: a */
    public void mo70590a(@AbstractC0208af View view, float f) {
        Float f2 = (Float) view.getTag(C0568R.C0570id.save_non_transition_alpha);
        if (f2 != null) {
            view.setAlpha(f2.floatValue() * f);
        } else {
            view.setAlpha(f);
        }
    }

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: c */
    public float mo70585c(@AbstractC0208af View view) {
        Float f = (Float) view.getTag(C0568R.C0570id.save_non_transition_alpha);
        if (f != null) {
            return view.getAlpha() / f.floatValue();
        }
        return view.getAlpha();
    }

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: d */
    public void mo70583d(@AbstractC0208af View view) {
        if (view.getTag(C0568R.C0570id.save_non_transition_alpha) == null) {
            view.setTag(C0568R.C0570id.save_non_transition_alpha, Float.valueOf(view.getAlpha()));
        }
    }

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: e */
    public void mo70582e(@AbstractC0208af View view) {
        if (view.getVisibility() == 0) {
            view.setTag(C0568R.C0570id.save_non_transition_alpha, null);
        }
    }

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: a */
    public void mo70588a(@AbstractC0208af View view, @AbstractC0208af Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            mo70588a(view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (!matrix2.isIdentity()) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: b */
    public void mo70586b(@AbstractC0208af View view, @AbstractC0208af Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            mo70586b(view2, matrix);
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

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: c */
    public void mo70584c(@AbstractC0208af View view, Matrix matrix) {
        if (matrix == null || matrix.isIdentity()) {
            view.setPivotX(view.getWidth() / 2);
            view.setPivotY(view.getHeight() / 2);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotation(0.0f);
            return;
        }
        float[] fArr = this.f2679a;
        if (fArr == null) {
            fArr = new float[9];
            this.f2679a = fArr;
        }
        matrix.getValues(fArr);
        float f = fArr[3];
        float sqrt = ((float) Math.sqrt(1.0f - (f * f))) * (fArr[0] < 0.0f ? -1 : 1);
        float degrees = (float) Math.toDegrees(Math.atan2(f, sqrt));
        float f2 = fArr[0] / sqrt;
        float f3 = fArr[4] / sqrt;
        float f4 = fArr[2];
        float f5 = fArr[5];
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setTranslationX(f4);
        view.setTranslationY(f5);
        view.setRotation(degrees);
        view.setScaleX(f2);
        view.setScaleY(f3);
    }

    @Override // android.support.transition.AbstractC0641az
    /* renamed from: a */
    public void mo70589a(View view, int i, int i2, int i3, int i4) {
        view.setLeft(i);
        view.setTop(i2);
        view.setRight(i3);
        view.setBottom(i4);
    }
}
