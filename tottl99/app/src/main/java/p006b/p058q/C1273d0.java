package p006b.p058q;

import android.annotation.SuppressLint;
import android.view.View;

/* renamed from: b.q.d0 */
/* loaded from: classes.dex */
class C1273d0 extends C1287i0 {

    /* renamed from: e */
    private static boolean f6175e = true;

    @Override // p006b.p058q.C1287i0
    /* renamed from: a */
    public void mo6419a(View view) {
    }

    @Override // p006b.p058q.C1287i0
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public float mo6420c(View view) {
        if (f6175e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f6175e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // p006b.p058q.C1287i0
    /* renamed from: d */
    public void mo6421d(View view) {
    }

    @Override // p006b.p058q.C1287i0
    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public void mo6422f(View view, float f) {
        if (f6175e) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f6175e = false;
            }
        }
        view.setAlpha(f);
    }
}
