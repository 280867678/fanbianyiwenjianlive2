package com.limit.cache.p337d;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: com.limit.cache.d.t */
/* loaded from: classes.dex */
public class C5375t {

    /* renamed from: a */
    private Fragment f20767a;

    /* renamed from: b */
    private AbstractC5374s f20768b;

    /* renamed from: c */
    private boolean f20769c;

    /* renamed from: d */
    private boolean f20770d;

    /* renamed from: e */
    private boolean f20771e;

    public C5375t(Fragment fragment) {
        this.f20767a = fragment;
        if (fragment instanceof AbstractC5374s) {
            this.f20768b = (AbstractC5374s) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现ImmersionOwner接口");
    }

    /* renamed from: a */
    public void mo20859a(Bundle bundle) {
        this.f20769c = true;
        Fragment fragment = this.f20767a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        if (this.f20768b.mo20853H()) {
            this.f20768b.mo20857t();
        }
        if (this.f20770d) {
            return;
        }
        this.f20768b.mo20854i();
        this.f20770d = true;
    }

    /* renamed from: b */
    public void mo20860b(Configuration configuration) {
        Fragment fragment = this.f20767a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        if (this.f20768b.mo20853H()) {
            this.f20768b.mo20857t();
        }
        this.f20768b.mo20855q();
    }

    /* renamed from: c */
    public void mo20861c(Bundle bundle) {
        Fragment fragment = this.f20767a;
        if (fragment == null || !fragment.getUserVisibleHint() || this.f20771e) {
            return;
        }
        this.f20768b.mo20858x();
        this.f20771e = true;
    }

    /* renamed from: d */
    public void mo20862d() {
        this.f20767a = null;
        this.f20768b = null;
    }

    /* renamed from: e */
    public void mo20863e(boolean z) {
        Fragment fragment = this.f20767a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }

    /* renamed from: f */
    public void mo20864f() {
        Fragment fragment = this.f20767a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        this.f20768b.mo20855q();
    }

    /* renamed from: g */
    public void mo20865g(boolean z) {
        Fragment fragment = this.f20767a;
        if (fragment != null) {
            if (!fragment.getUserVisibleHint()) {
                if (!this.f20769c) {
                    return;
                }
                this.f20768b.mo20856r();
                return;
            }
            if (!this.f20771e) {
                this.f20768b.mo20858x();
                this.f20771e = true;
            }
            if (!this.f20769c || !this.f20767a.getUserVisibleHint()) {
                return;
            }
            if (this.f20768b.mo20853H()) {
                this.f20768b.mo20857t();
            }
            if (!this.f20770d) {
                this.f20768b.mo20854i();
                this.f20770d = true;
            }
            this.f20768b.mo20855q();
        }
    }
}
