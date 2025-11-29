package a.t;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public class f0 extends e0 {
    @Override // a.t.b0, a.t.g0
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // a.t.d0, a.t.g0
    public void d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // a.t.b0, a.t.g0
    public void e(View view, float f2) {
        view.setTransitionAlpha(f2);
    }

    @Override // a.t.e0, a.t.g0
    public void f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // a.t.c0, a.t.g0
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // a.t.c0, a.t.g0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
