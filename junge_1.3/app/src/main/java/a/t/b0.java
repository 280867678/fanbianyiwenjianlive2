package a.t;

import android.annotation.SuppressLint;
import android.view.View;

/* loaded from: classes.dex */
public class b0 extends g0 {

    /* renamed from: e  reason: collision with root package name */
    public static boolean f1373e = true;

    @Override // a.t.g0
    public void a(View view) {
    }

    @Override // a.t.g0
    @SuppressLint({"NewApi"})
    public float b(View view) {
        if (f1373e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f1373e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // a.t.g0
    public void c(View view) {
    }

    @Override // a.t.g0
    @SuppressLint({"NewApi"})
    public void e(View view, float f2) {
        if (f1373e) {
            try {
                view.setTransitionAlpha(f2);
                return;
            } catch (NoSuchMethodError unused) {
                f1373e = false;
            }
        }
        view.setAlpha(f2);
    }
}
