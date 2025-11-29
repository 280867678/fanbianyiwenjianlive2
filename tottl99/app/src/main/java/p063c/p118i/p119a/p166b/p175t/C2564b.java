package p063c.p118i.p119a.p166b.p175t;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: c.i.a.b.t.b */
/* loaded from: classes.dex */
public final class C2564b {

    /* renamed from: a */
    private final View f11789a;

    /* renamed from: b */
    private boolean f11790b = false;

    /* renamed from: c */
    private int f11791c = 0;

    public C2564b(AbstractC2563a abstractC2563a) {
        this.f11789a = (View) abstractC2563a;
    }

    /* renamed from: a */
    private void m12753a() {
        ViewParent parent = this.f11789a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).mo2523p(this.f11789a);
        }
    }

    /* renamed from: b */
    public int mo9239b() {
        return this.f11791c;
    }

    /* renamed from: c */
    public boolean mo9240c() {
        return this.f11790b;
    }

    /* renamed from: d */
    public void mo9241d(Bundle bundle) {
        this.f11790b = bundle.getBoolean("expanded", false);
        this.f11791c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f11790b) {
            m12753a();
        }
    }

    /* renamed from: e */
    public Bundle mo9242e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f11790b);
        bundle.putInt("expandedComponentIdHint", this.f11791c);
        return bundle;
    }

    /* renamed from: f */
    public void mo9243f(int i) {
        this.f11791c = i;
    }
}
