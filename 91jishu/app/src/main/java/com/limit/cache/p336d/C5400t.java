package com.limit.cache.p336d;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: com.limit.cache.d.t */
/* loaded from: classes.dex */
public class C5400t {

    /* renamed from: a */
    private Fragment f22920a;

    /* renamed from: b */
    private AbstractC5399s f22921b;

    /* renamed from: c */
    private boolean f22922c;

    /* renamed from: d */
    private boolean f22923d;

    /* renamed from: e */
    private boolean f22924e;

    public C5400t(Fragment fragment) {
        this.f22920a = fragment;
        if (fragment instanceof AbstractC5399s) {
            this.f22921b = (AbstractC5399s) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现ImmersionOwner接口");
    }

    /* renamed from: a */
    public void m7390a(Bundle bundle) {
        this.f22922c = true;
        Fragment fragment = this.f22920a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        if (this.f22921b.mo6879H()) {
            this.f22921b.mo6877t();
        }
        if (this.f22923d) {
            return;
        }
        this.f22921b.mo6878i();
        this.f22923d = true;
    }

    /* renamed from: b */
    public void m7389b(Configuration configuration) {
        Fragment fragment = this.f22920a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        if (this.f22921b.mo6879H()) {
            this.f22921b.mo6877t();
        }
        this.f22921b.mo5497q();
    }

    /* renamed from: c */
    public void m7388c(Bundle bundle) {
        Fragment fragment = this.f22920a;
        if (fragment == null || !fragment.getUserVisibleHint() || this.f22924e) {
            return;
        }
        this.f22921b.mo6876x();
        this.f22924e = true;
    }

    /* renamed from: d */
    public void m7387d() {
        this.f22920a = null;
        this.f22921b = null;
    }

    /* renamed from: e */
    public void m7386e(boolean z) {
        Fragment fragment = this.f22920a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }

    /* renamed from: f */
    public void m7385f() {
        Fragment fragment = this.f22920a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        this.f22921b.mo5497q();
    }

    /* renamed from: g */
    public void m7384g(boolean z) {
        Fragment fragment = this.f22920a;
        if (fragment != null) {
            if (!fragment.getUserVisibleHint()) {
                if (!this.f22922c) {
                    return;
                }
                this.f22921b.mo5495r();
                return;
            }
            if (!this.f22924e) {
                this.f22921b.mo6876x();
                this.f22924e = true;
            }
            if (!this.f22922c || !this.f22920a.getUserVisibleHint()) {
                return;
            }
            if (this.f22921b.mo6879H()) {
                this.f22921b.mo6877t();
            }
            if (!this.f22923d) {
                this.f22921b.mo6878i();
                this.f22923d = true;
            }
            this.f22921b.mo5497q();
        }
    }
}
