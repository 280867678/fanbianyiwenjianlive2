package tencent.p459o1;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* renamed from: tencent.o1.u */
/* loaded from: classes.dex */
public class ViewUtilsApi21 extends ViewUtilsApi19 {

    /* renamed from: d */
    public static boolean f15408d = true;

    /* renamed from: e */
    public static boolean f15409e = true;

    @Override // tencent.p459o1.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: g */
    public void mo6439g(View view, Matrix matrix) {
        if (f15408d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f15408d = false;
            }
        }
    }

    @Override // tencent.p459o1.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: h */
    public void mo6438h(View view, Matrix matrix) {
        if (f15409e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f15409e = false;
            }
        }
    }
}
