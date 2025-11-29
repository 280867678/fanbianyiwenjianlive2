package p063c.p120j.p121a.p168b.p177t;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: c.j.a.b.t.b */
/* loaded from: classes.dex */
public final class C2606b {

    /* renamed from: a */
    private final View f11823a;

    /* renamed from: b */
    private boolean f11824b = false;

    /* renamed from: c */
    private int f11825c = 0;

    public C2606b(AbstractC2605a abstractC2605a) {
        this.f11823a = (View) abstractC2605a;
    }

    /* renamed from: a */
    private void m17670a() {
        ViewParent parent = this.f11823a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m25830p(this.f11823a);
        }
    }

    /* renamed from: b */
    public int m17669b() {
        return this.f11825c;
    }

    /* renamed from: c */
    public boolean m17668c() {
        return this.f11824b;
    }

    /* renamed from: d */
    public void m17667d(Bundle bundle) {
        this.f11824b = bundle.getBoolean("expanded", false);
        this.f11825c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f11824b) {
            m17670a();
        }
    }

    /* renamed from: e */
    public Bundle m17666e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f11824b);
        bundle.putInt("expandedComponentIdHint", this.f11825c);
        return bundle;
    }

    /* renamed from: f */
    public void m17665f(int i) {
        this.f11825c = i;
    }
}
