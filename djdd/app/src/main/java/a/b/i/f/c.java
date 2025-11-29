package a.b.i.f;

import a.b.a.v;
import android.os.Bundle;
import android.support.design.widget.CoordinatorLayout;
import android.view.View;

/* compiled from: ExpandableWidgetHelper.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final View f127a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f128b = false;
    @v

    /* renamed from: c  reason: collision with root package name */
    private int f129c = 0;

    public c(b bVar) {
        this.f127a = (View) bVar;
    }

    private void d() {
        CoordinatorLayout parent = this.f127a.getParent();
        if (parent instanceof CoordinatorLayout) {
            parent.a(this.f127a);
        }
    }

    public boolean a(boolean z) {
        if (this.f128b == z) {
            return false;
        }
        this.f128b = z;
        d();
        return true;
    }

    public boolean b() {
        return this.f128b;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f128b);
        bundle.putInt("expandedComponentIdHint", this.f129c);
        return bundle;
    }

    public void a(Bundle bundle) {
        this.f128b = bundle.getBoolean("expanded", false);
        this.f129c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f128b) {
            d();
        }
    }

    public void a(@v int i2) {
        this.f129c = i2;
    }

    @v
    public int a() {
        return this.f129c;
    }
}
