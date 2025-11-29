package e.t.a.i.j0.q;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;

/* compiled from: ImmersionProxy.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public Fragment f13944a;

    /* renamed from: b  reason: collision with root package name */
    public a f13945b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13946c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f13947d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13948e;

    public b(Fragment fragment) {
        this.f13944a = fragment;
        if (fragment instanceof a) {
            this.f13945b = (a) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现ImmersionOwner接口");
    }

    public void a(@Nullable Bundle bundle) {
        this.f13946c = true;
        Fragment fragment = this.f13944a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            if (this.f13945b.i()) {
                this.f13945b.f();
            }
            if (!this.f13947d) {
                this.f13945b.k();
                this.f13947d = true;
            }
        }
    }

    public void b(boolean z) {
        Fragment fragment = this.f13944a;
        if (fragment == null) {
            return;
        }
        if (fragment.getUserVisibleHint()) {
            if (!this.f13948e) {
                this.f13945b.p();
                this.f13948e = true;
            }
            if (this.f13946c && this.f13944a.getUserVisibleHint()) {
                if (this.f13945b.i()) {
                    this.f13945b.f();
                }
                if (!this.f13947d) {
                    this.f13945b.k();
                    this.f13947d = true;
                }
                this.f13945b.m();
            }
        } else if (this.f13946c) {
            this.f13945b.o();
        }
    }

    public void c() {
        Fragment fragment = this.f13944a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            this.f13945b.m();
        }
    }

    public void a() {
        this.f13944a = null;
        this.f13945b = null;
    }

    public void a(Configuration configuration) {
        Fragment fragment = this.f13944a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            if (this.f13945b.i()) {
                this.f13945b.f();
            }
            this.f13945b.m();
        }
    }

    public void a(boolean z) {
        Fragment fragment = this.f13944a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }

    public void b(@Nullable Bundle bundle) {
        Fragment fragment = this.f13944a;
        if (fragment != null && fragment.getUserVisibleHint() && !this.f13948e) {
            this.f13945b.p();
            this.f13948e = true;
        }
    }

    public void b() {
        if (this.f13944a != null) {
            this.f13945b.o();
        }
    }
}
