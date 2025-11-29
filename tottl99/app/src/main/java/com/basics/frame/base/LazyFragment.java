package com.basics.frame.base;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes.dex */
public abstract class LazyFragment extends BaseFragment {

    /* renamed from: c */
    private Boolean f13544c;

    /* renamed from: d */
    private Boolean f13545d = Boolean.TRUE;

    /* renamed from: e */
    public Boolean f13546e;

    public LazyFragment() {
        Boolean bool = Boolean.FALSE;
        this.f13544c = bool;
        this.f13546e = bool;
    }

    /* renamed from: K */
    public abstract void mo12193K();

    /* renamed from: L */
    public void mo12194L() {
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        mo12193K();
        this.f13544c = Boolean.TRUE;
        if (!this.f13546e.booleanValue() || !this.f13545d.booleanValue()) {
            return;
        }
        mo12194L();
        this.f13545d = Boolean.FALSE;
    }

    /* renamed from: q */
    public void mo12195q() {
    }

    /* renamed from: r */
    public void mo12196r() {
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f13546e = Boolean.valueOf(z);
        if (z && this.f13544c.booleanValue() && this.f13545d.booleanValue()) {
            mo12194L();
            this.f13545d = Boolean.FALSE;
        }
        if (z && this.f13544c.booleanValue()) {
            mo12195q();
        }
        if (z || !this.f13544c.booleanValue()) {
            return;
        }
        mo12196r();
    }
}
