package p006b.p058q;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: b.q.h0 */
/* loaded from: classes.dex */
class C1303h0 extends C1301g0 {
    @Override // p006b.p058q.C1291d0, p006b.p058q.C1305i0
    /* renamed from: c */
    public float mo21055c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p006b.p058q.C1299f0, p006b.p058q.C1305i0
    /* renamed from: e */
    public void mo21053e(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // p006b.p058q.C1291d0, p006b.p058q.C1305i0
    /* renamed from: f */
    public void mo21052f(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // p006b.p058q.C1301g0, p006b.p058q.C1305i0
    /* renamed from: g */
    public void mo21051g(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // p006b.p058q.C1297e0, p006b.p058q.C1305i0
    /* renamed from: h */
    public void mo21050h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p006b.p058q.C1297e0, p006b.p058q.C1305i0
    /* renamed from: i */
    public void mo21049i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
