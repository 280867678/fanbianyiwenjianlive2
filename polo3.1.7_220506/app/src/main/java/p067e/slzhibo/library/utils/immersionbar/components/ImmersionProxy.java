package p067e.slzhibo.library.utils.immersionbar.components;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;

/* renamed from: e.t.a.i.j0.q.b */
/* loaded from: classes2.dex */
public class ImmersionProxy {

    /* renamed from: a */
    public Fragment f20181a;

    /* renamed from: b */
    public ImmersionOwner f20182b;

    /* renamed from: c */
    public boolean f20183c;

    /* renamed from: d */
    public boolean f20184d;

    /* renamed from: e */
    public boolean f20185e;

    public ImmersionProxy(Fragment fragment) {
        this.f20181a = fragment;
        if (fragment instanceof ImmersionOwner) {
            this.f20182b = (ImmersionOwner) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现ImmersionOwner接口");
    }

    /* renamed from: a */
    public void m1368a(@Nullable Bundle bundle) {
        this.f20183c = true;
        Fragment fragment = this.f20181a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            if (this.f20182b.mo1375i()) {
                this.f20182b.m1376f();
            }
            if (!this.f20184d) {
                this.f20182b.mo1374k();
                this.f20184d = true;
            }
        }
    }

    /* renamed from: b */
    public void m1364b(boolean z) {
        Fragment fragment = this.f20181a;
        if (fragment == null) {
            return;
        }
        if (fragment.getUserVisibleHint()) {
            if (!this.f20185e) {
                this.f20182b.mo1371p();
                this.f20185e = true;
            }
            if (this.f20183c && this.f20181a.getUserVisibleHint()) {
                if (this.f20182b.mo1375i()) {
                    this.f20182b.m1376f();
                }
                if (!this.f20184d) {
                    this.f20182b.mo1374k();
                    this.f20184d = true;
                }
                this.f20182b.mo1373m();
            }
        } else if (this.f20183c) {
            this.f20182b.mo1372o();
        }
    }

    /* renamed from: c */
    public void m1363c() {
        Fragment fragment = this.f20181a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            this.f20182b.mo1373m();
        }
    }

    /* renamed from: a */
    public void m1370a() {
        this.f20181a = null;
        this.f20182b = null;
    }

    /* renamed from: a */
    public void m1369a(Configuration configuration) {
        Fragment fragment = this.f20181a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            if (this.f20182b.mo1375i()) {
                this.f20182b.m1376f();
            }
            this.f20182b.mo1373m();
        }
    }

    /* renamed from: a */
    public void m1367a(boolean z) {
        Fragment fragment = this.f20181a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }

    /* renamed from: b */
    public void m1365b(@Nullable Bundle bundle) {
        Fragment fragment = this.f20181a;
        if (fragment != null && fragment.getUserVisibleHint() && !this.f20185e) {
            this.f20182b.mo1371p();
            this.f20185e = true;
        }
    }

    /* renamed from: b */
    public void m1366b() {
        if (this.f20181a != null) {
            this.f20182b.mo1372o();
        }
    }
}
