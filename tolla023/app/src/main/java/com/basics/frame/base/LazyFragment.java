package com.basics.frame.base;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes.dex */
public abstract class LazyFragment extends BaseFragment {

    /* renamed from: c */
    private Boolean f13692c;

    /* renamed from: d */
    private Boolean f13693d = Boolean.TRUE;

    /* renamed from: e */
    public Boolean f13694e;

    public LazyFragment() {
        Boolean bool = Boolean.FALSE;
        this.f13692c = bool;
        this.f13694e = bool;
    }

    /* renamed from: O */
    public abstract void mo5822O();

    /* renamed from: P */
    public void mo5821P() {
    }

    /* renamed from: m */
    public void m15546m() {
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        mo5822O();
        this.f13692c = Boolean.TRUE;
        if (!this.f13694e.booleanValue() || !this.f13693d.booleanValue()) {
            return;
        }
        mo5821P();
        this.f13693d = Boolean.FALSE;
    }

    /* renamed from: q */
    public void mo6978q() {
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f13694e = Boolean.valueOf(z);
        if (z && this.f13692c.booleanValue() && this.f13693d.booleanValue()) {
            mo5821P();
            this.f13693d = Boolean.FALSE;
        }
        if (z && this.f13692c.booleanValue()) {
            m15546m();
        }
        if (z || !this.f13692c.booleanValue()) {
            return;
        }
        mo6978q();
    }
}
