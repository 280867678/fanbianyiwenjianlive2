package com.gyf.immersionbar.components;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;

/* renamed from: com.gyf.immersionbar.components.f */
/* loaded from: classes4.dex */
public class C7525f {

    /* renamed from: a */
    private Fragment f25163a;

    /* renamed from: b */
    private AbstractC7524e f25164b;

    /* renamed from: c */
    private boolean f25165c;

    public C7525f(Fragment fragment) {
        this.f25163a = fragment;
        if (fragment instanceof AbstractC7524e) {
            this.f25164b = (AbstractC7524e) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现SimpleImmersionOwner接口");
    }

    /* renamed from: a */
    public void m44831a(boolean z) {
        m44828c();
    }

    /* renamed from: a */
    public void m44832a(@AbstractC0209ag Bundle bundle) {
        this.f25165c = true;
        m44828c();
    }

    /* renamed from: a */
    public void m44834a() {
        this.f25163a = null;
        this.f25164b = null;
    }

    /* renamed from: a */
    public void m44833a(Configuration configuration) {
        m44828c();
    }

    /* renamed from: b */
    public void m44829b(boolean z) {
        Fragment fragment = this.f25163a;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }

    /* renamed from: b */
    public boolean m44830b() {
        Fragment fragment = this.f25163a;
        if (fragment != null) {
            return fragment.getUserVisibleHint();
        }
        return false;
    }

    /* renamed from: c */
    private void m44828c() {
        Fragment fragment = this.f25163a;
        if (fragment != null && this.f25165c && fragment.getUserVisibleHint() && this.f25164b.mo44836a()) {
            this.f25164b.m44835b();
        }
    }
}
