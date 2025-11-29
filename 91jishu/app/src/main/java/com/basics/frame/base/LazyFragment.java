package com.basics.frame.base;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes.dex */
public abstract class LazyFragment extends BaseFragment {

    /* renamed from: c */
    private Boolean f13550c;

    /* renamed from: d */
    private Boolean f13551d = Boolean.TRUE;

    /* renamed from: e */
    public Boolean f13552e;

    public LazyFragment() {
        Boolean bool = Boolean.FALSE;
        this.f13550c = bool;
        this.f13552e = bool;
    }

    /* renamed from: K */
    public abstract void mo5551K();

    /* renamed from: L */
    public void mo5550L() {
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        mo5551K();
        this.f13550c = Boolean.TRUE;
        if (!this.f13552e.booleanValue() || !this.f13551d.booleanValue()) {
            return;
        }
        mo5550L();
        this.f13551d = Boolean.FALSE;
    }

    /* renamed from: q */
    public void m14609q() {
    }

    /* renamed from: r */
    public void mo6491r() {
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f13552e = Boolean.valueOf(z);
        if (z && this.f13550c.booleanValue() && this.f13551d.booleanValue()) {
            mo5550L();
            this.f13551d = Boolean.FALSE;
        }
        if (z && this.f13550c.booleanValue()) {
            m14609q();
        }
        if (z || !this.f13550c.booleanValue()) {
            return;
        }
        mo6491r();
    }
}
