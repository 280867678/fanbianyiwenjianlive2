package e.t.a.i.j0.q;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;

/* compiled from: SimpleImmersionProxy.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public Fragment f13949a;

    /* renamed from: b  reason: collision with root package name */
    public c f13950b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13951c;

    public d(Fragment fragment) {
        this.f13949a = fragment;
        if (fragment instanceof c) {
            this.f13950b = (c) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现SimpleImmersionOwner接口");
    }

    public void a(@Nullable Bundle bundle) {
        this.f13951c = true;
        b();
    }

    public void b(boolean z) {
        b();
    }

    public final void b() {
        Fragment fragment = this.f13949a;
        if (fragment != null && this.f13951c && fragment.getUserVisibleHint() && this.f13950b.i()) {
            this.f13950b.f();
        }
    }

    public void a() {
        this.f13949a = null;
        this.f13950b = null;
    }

    public void a(Configuration configuration) {
        b();
    }

    public void a(boolean z) {
        Fragment fragment = this.f13949a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }
}
