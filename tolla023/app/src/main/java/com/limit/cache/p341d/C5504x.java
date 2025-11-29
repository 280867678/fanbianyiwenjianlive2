package com.limit.cache.p341d;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: com.limit.cache.d.x */
/* loaded from: classes.dex */
public class C5504x {

    /* renamed from: a */
    private Fragment f23203a;

    /* renamed from: b */
    private AbstractC5503w f23204b;

    /* renamed from: c */
    private boolean f23205c;

    /* renamed from: d */
    private boolean f23206d;

    /* renamed from: e */
    private boolean f23207e;

    public C5504x(Fragment fragment) {
        this.f23203a = fragment;
        if (fragment instanceof AbstractC5503w) {
            this.f23204b = (AbstractC5503w) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现ImmersionOwner接口");
    }

    /* renamed from: a */
    public void m8176a(Bundle bundle) {
        this.f23205c = true;
        Fragment fragment = this.f23203a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        if (this.f23204b.mo7485K()) {
            this.f23204b.mo7483s();
        }
        if (this.f23206d) {
            return;
        }
        this.f23204b.mo7484h();
        this.f23206d = true;
    }

    /* renamed from: b */
    public void m8175b(Configuration configuration) {
        Fragment fragment = this.f23203a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        if (this.f23204b.mo7485K()) {
            this.f23204b.mo7483s();
        }
        this.f23204b.mo5584m();
    }

    /* renamed from: c */
    public void m8174c(Bundle bundle) {
        Fragment fragment = this.f23203a;
        if (fragment == null || !fragment.getUserVisibleHint() || this.f23207e) {
            return;
        }
        this.f23204b.mo7482y();
        this.f23207e = true;
    }

    /* renamed from: d */
    public void m8173d() {
        this.f23203a = null;
        this.f23204b = null;
    }

    /* renamed from: e */
    public void m8172e(boolean z) {
        Fragment fragment = this.f23203a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }

    /* renamed from: f */
    public void m8171f() {
        Fragment fragment = this.f23203a;
        if (fragment == null || !fragment.getUserVisibleHint()) {
            return;
        }
        this.f23204b.mo5584m();
    }

    /* renamed from: g */
    public void m8170g(boolean z) {
        Fragment fragment = this.f23203a;
        if (fragment != null) {
            if (!fragment.getUserVisibleHint()) {
                if (!this.f23205c) {
                    return;
                }
                this.f23204b.mo5579q();
                return;
            }
            if (!this.f23207e) {
                this.f23204b.mo7482y();
                this.f23207e = true;
            }
            if (!this.f23205c || !this.f23203a.getUserVisibleHint()) {
                return;
            }
            if (this.f23204b.mo7485K()) {
                this.f23204b.mo7483s();
            }
            if (!this.f23206d) {
                this.f23204b.mo7484h();
                this.f23206d = true;
            }
            this.f23204b.mo5584m();
        }
    }
}
