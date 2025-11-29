package a.t;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public class c0 extends b0 {

    /* renamed from: f  reason: collision with root package name */
    public static boolean f1385f = true;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f1386g = true;

    @Override // a.t.g0
    @SuppressLint({"NewApi"})
    public void g(View view, Matrix matrix) {
        if (f1385f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f1385f = false;
            }
        }
    }

    @Override // a.t.g0
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (f1386g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f1386g = false;
            }
        }
    }
}
