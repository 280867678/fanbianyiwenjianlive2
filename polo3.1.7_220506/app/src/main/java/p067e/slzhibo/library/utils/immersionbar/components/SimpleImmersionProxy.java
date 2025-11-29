package p067e.slzhibo.library.utils.immersionbar.components;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;

/* renamed from: e.t.a.i.j0.q.d */
/* loaded from: classes2.dex */
public class SimpleImmersionProxy {

    /* renamed from: a */
    public Fragment f20186a;

    /* renamed from: b */
    public SimpleImmersionOwner f20187b;

    /* renamed from: c */
    public boolean f20188c;

    public SimpleImmersionProxy(Fragment fragment) {
        this.f20186a = fragment;
        if (fragment instanceof SimpleImmersionOwner) {
            this.f20187b = (SimpleImmersionOwner) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现SimpleImmersionOwner接口");
    }

    /* renamed from: a */
    public void m1358a(@Nullable Bundle bundle) {
        this.f20188c = true;
        m1356b();
    }

    /* renamed from: b */
    public void m1355b(boolean z) {
        m1356b();
    }

    /* renamed from: b */
    public final void m1356b() {
        Fragment fragment = this.f20186a;
        if (fragment != null && this.f20188c && fragment.getUserVisibleHint() && this.f20187b.mo1361i()) {
            this.f20187b.m1362f();
        }
    }

    /* renamed from: a */
    public void m1360a() {
        this.f20186a = null;
        this.f20187b = null;
    }

    /* renamed from: a */
    public void m1359a(Configuration configuration) {
        m1356b();
    }

    /* renamed from: a */
    public void m1357a(boolean z) {
        Fragment fragment = this.f20186a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }
}
