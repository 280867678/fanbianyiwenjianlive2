package com.gyf.immersionbar.components;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;

/* renamed from: com.gyf.immersionbar.components.c */
/* loaded from: classes4.dex */
public class C7522c {

    /* renamed from: a */
    private Fragment f25158a;

    /* renamed from: b */
    private AbstractC7521b f25159b;

    /* renamed from: c */
    private boolean f25160c;

    /* renamed from: d */
    private boolean f25161d;

    /* renamed from: e */
    private boolean f25162e;

    public C7522c(Fragment fragment) {
        this.f25158a = fragment;
        if (fragment instanceof AbstractC7521b) {
            this.f25159b = (AbstractC7521b) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现ImmersionOwner接口");
    }

    /* renamed from: a */
    public void m44842a(boolean z) {
        Fragment fragment = this.f25158a;
        if (fragment == null) {
            return;
        }
        if (fragment.getUserVisibleHint()) {
            if (!this.f25162e) {
                this.f25159b.mo44851a();
                this.f25162e = true;
            }
            if (this.f25160c && this.f25158a.getUserVisibleHint()) {
                if (this.f25159b.mo44847e()) {
                    this.f25159b.m44846f();
                }
                if (!this.f25161d) {
                    this.f25159b.mo44850b();
                    this.f25161d = true;
                }
                this.f25159b.mo44849c();
            }
        } else if (this.f25160c) {
            this.f25159b.mo44848d();
        }
    }

    /* renamed from: a */
    public void m44843a(@AbstractC0209ag Bundle bundle) {
        Fragment fragment = this.f25158a;
        if (fragment != null && fragment.getUserVisibleHint() && !this.f25162e) {
            this.f25159b.mo44851a();
            this.f25162e = true;
        }
    }

    /* renamed from: b */
    public void m44840b(@AbstractC0209ag Bundle bundle) {
        this.f25160c = true;
        Fragment fragment = this.f25158a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            if (this.f25159b.mo44847e()) {
                this.f25159b.m44846f();
            }
            if (!this.f25161d) {
                this.f25159b.mo44850b();
                this.f25161d = true;
            }
        }
    }

    /* renamed from: a */
    public void m44845a() {
        Fragment fragment = this.f25158a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            this.f25159b.mo44849c();
        }
    }

    /* renamed from: b */
    public void m44841b() {
        if (this.f25158a != null) {
            this.f25159b.mo44848d();
        }
    }

    /* renamed from: c */
    public void m44838c() {
        this.f25158a = null;
        this.f25159b = null;
    }

    /* renamed from: a */
    public void m44844a(Configuration configuration) {
        Fragment fragment = this.f25158a;
        if (fragment != null && fragment.getUserVisibleHint()) {
            if (this.f25159b.mo44847e()) {
                this.f25159b.m44846f();
            }
            this.f25159b.mo44849c();
        }
    }

    /* renamed from: b */
    public void m44839b(boolean z) {
        Fragment fragment = this.f25158a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }

    /* renamed from: d */
    public boolean m44837d() {
        Fragment fragment = this.f25158a;
        if (fragment != null) {
            return fragment.getUserVisibleHint();
        }
        return false;
    }
}
