package p006b.p058q;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: b.q.h0 */
/* loaded from: classes.dex */
class C1285h0 extends C1283g0 {
    @Override // p006b.p058q.C1273d0, p006b.p058q.C1287i0
    /* renamed from: c */
    public float mo6420c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p006b.p058q.C1281f0, p006b.p058q.C1287i0
    /* renamed from: e */
    public void mo6426e(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // p006b.p058q.C1273d0, p006b.p058q.C1287i0
    /* renamed from: f */
    public void mo6422f(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // p006b.p058q.C1283g0, p006b.p058q.C1287i0
    /* renamed from: g */
    public void mo6428g(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // p006b.p058q.C1279e0, p006b.p058q.C1287i0
    /* renamed from: h */
    public void mo6424h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p006b.p058q.C1279e0, p006b.p058q.C1287i0
    /* renamed from: i */
    public void mo6425i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
