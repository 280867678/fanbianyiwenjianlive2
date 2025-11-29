package p006b.p058q;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* renamed from: b.q.e0 */
/* loaded from: classes.dex */
class C1297e0 extends C1291d0 {

    /* renamed from: f */
    private static boolean f6196f = true;

    /* renamed from: g */
    private static boolean f6197g = true;

    @Override // p006b.p058q.C1305i0
    @SuppressLint({"NewApi"})
    /* renamed from: h */
    public void mo21050h(View view, Matrix matrix) {
        if (f6196f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f6196f = false;
            }
        }
    }

    @Override // p006b.p058q.C1305i0
    @SuppressLint({"NewApi"})
    /* renamed from: i */
    public void mo21049i(View view, Matrix matrix) {
        if (f6197g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f6197g = false;
            }
        }
    }
}
