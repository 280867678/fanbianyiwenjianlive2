package p006b.p058q;

import android.annotation.SuppressLint;
import android.view.View;

/* renamed from: b.q.d0 */
/* loaded from: classes.dex */
class C1299d0 extends C1313i0 {

    /* renamed from: e */
    private static boolean f6168e = true;

    @Override // p006b.p058q.C1313i0
    /* renamed from: a */
    public void mo22102a(View view) {
    }

    @Override // p006b.p058q.C1313i0
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public float mo22100c(View view) {
        if (f6168e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f6168e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // p006b.p058q.C1313i0
    /* renamed from: d */
    public void mo22099d(View view) {
    }

    @Override // p006b.p058q.C1313i0
    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public void mo22097f(View view, float f) {
        if (f6168e) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f6168e = false;
            }
        }
        view.setAlpha(f);
    }
}
