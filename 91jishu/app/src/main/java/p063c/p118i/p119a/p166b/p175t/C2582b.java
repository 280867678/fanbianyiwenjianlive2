package p063c.p118i.p119a.p166b.p175t;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: c.i.a.b.t.b */
/* loaded from: classes.dex */
public final class C2582b {

    /* renamed from: a */
    private final View f11795a;

    /* renamed from: b */
    private boolean f11796b = false;

    /* renamed from: c */
    private int f11797c = 0;

    public C2582b(AbstractC2581a abstractC2581a) {
        this.f11795a = (View) abstractC2581a;
    }

    /* renamed from: a */
    private void m16663a() {
        ViewParent parent = this.f11795a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m24795p(this.f11795a);
        }
    }

    /* renamed from: b */
    public int m16662b() {
        return this.f11797c;
    }

    /* renamed from: c */
    public boolean m16661c() {
        return this.f11796b;
    }

    /* renamed from: d */
    public void m16660d(Bundle bundle) {
        this.f11796b = bundle.getBoolean("expanded", false);
        this.f11797c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f11796b) {
            m16663a();
        }
    }

    /* renamed from: e */
    public Bundle m16659e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f11796b);
        bundle.putInt("expandedComponentIdHint", this.f11797c);
        return bundle;
    }

    /* renamed from: f */
    public void m16658f(int i) {
        this.f11797c = i;
    }
}
