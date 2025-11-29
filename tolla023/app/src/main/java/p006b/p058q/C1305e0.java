package p006b.p058q;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* renamed from: b.q.e0 */
/* loaded from: classes.dex */
class C1305e0 extends C1299d0 {

    /* renamed from: f */
    private static boolean f6183f = true;

    /* renamed from: g */
    private static boolean f6184g = true;

    @Override // p006b.p058q.C1313i0
    @SuppressLint({"NewApi"})
    /* renamed from: h */
    public void mo22095h(View view, Matrix matrix) {
        if (f6183f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f6183f = false;
            }
        }
    }

    @Override // p006b.p058q.C1313i0
    @SuppressLint({"NewApi"})
    /* renamed from: i */
    public void mo22094i(View view, Matrix matrix) {
        if (f6184g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f6184g = false;
            }
        }
    }
}
