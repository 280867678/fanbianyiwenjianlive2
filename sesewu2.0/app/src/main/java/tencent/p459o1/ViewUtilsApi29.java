package tencent.p459o1;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: tencent.o1.x */
/* loaded from: classes.dex */
public class ViewUtilsApi29 extends ViewUtilsApi23 {
    @Override // tencent.p459o1.ViewUtilsApi19, tencent.p459o1.ViewUtilsBase
    /* renamed from: b */
    public float mo6444b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // tencent.p459o1.ViewUtilsApi22, tencent.p459o1.ViewUtilsBase
    /* renamed from: d */
    public void mo6442d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // tencent.p459o1.ViewUtilsApi19, tencent.p459o1.ViewUtilsBase
    /* renamed from: e */
    public void mo6441e(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // tencent.p459o1.ViewUtilsApi23, tencent.p459o1.ViewUtilsBase
    /* renamed from: f */
    public void mo6440f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // tencent.p459o1.ViewUtilsApi21, tencent.p459o1.ViewUtilsBase
    /* renamed from: g */
    public void mo6439g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // tencent.p459o1.ViewUtilsApi21, tencent.p459o1.ViewUtilsBase
    /* renamed from: h */
    public void mo6438h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
