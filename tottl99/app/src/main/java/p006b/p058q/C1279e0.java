package p006b.p058q;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* renamed from: b.q.e0 */
/* loaded from: classes.dex */
class C1279e0 extends C1273d0 {

    /* renamed from: f */
    private static boolean f6190f = true;

    /* renamed from: g */
    private static boolean f6191g = true;

    @Override // p006b.p058q.C1287i0
    @SuppressLint({"NewApi"})
    /* renamed from: h */
    public void mo6424h(View view, Matrix matrix) {
        if (f6190f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f6190f = false;
            }
        }
    }

    @Override // p006b.p058q.C1287i0
    @SuppressLint({"NewApi"})
    /* renamed from: i */
    public void mo6425i(View view, Matrix matrix) {
        if (f6191g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f6191g = false;
            }
        }
    }
}
