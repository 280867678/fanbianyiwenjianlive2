package p006b.p058q;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: b.q.h0 */
/* loaded from: classes.dex */
class C1311h0 extends C1309g0 {
    @Override // p006b.p058q.C1299d0, p006b.p058q.C1313i0
    /* renamed from: c */
    public float mo22100c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p006b.p058q.C1307f0, p006b.p058q.C1313i0
    /* renamed from: e */
    public void mo22098e(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // p006b.p058q.C1299d0, p006b.p058q.C1313i0
    /* renamed from: f */
    public void mo22097f(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // p006b.p058q.C1309g0, p006b.p058q.C1313i0
    /* renamed from: g */
    public void mo22096g(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // p006b.p058q.C1305e0, p006b.p058q.C1313i0
    /* renamed from: h */
    public void mo22095h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p006b.p058q.C1305e0, p006b.p058q.C1313i0
    /* renamed from: i */
    public void mo22094i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
