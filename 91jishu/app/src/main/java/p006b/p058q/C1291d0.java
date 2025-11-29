package p006b.p058q;

import android.annotation.SuppressLint;
import android.view.View;

/* renamed from: b.q.d0 */
/* loaded from: classes.dex */
class C1291d0 extends C1305i0 {

    /* renamed from: e */
    private static boolean f6181e = true;

    @Override // p006b.p058q.C1305i0
    /* renamed from: a */
    public void mo21057a(View view) {
    }

    @Override // p006b.p058q.C1305i0
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public float mo21055c(View view) {
        if (f6181e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f6181e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // p006b.p058q.C1305i0
    /* renamed from: d */
    public void mo21054d(View view) {
    }

    @Override // p006b.p058q.C1305i0
    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public void mo21052f(View view, float f) {
        if (f6181e) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f6181e = false;
            }
        }
        view.setAlpha(f);
    }
}
