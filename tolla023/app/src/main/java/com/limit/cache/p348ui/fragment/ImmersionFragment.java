package com.limit.cache.p348ui.fragment;

import android.content.res.Configuration;
import android.os.Bundle;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.p341d.AbstractC5503w;
import com.limit.cache.p341d.C5504x;

/* renamed from: com.limit.cache.ui.fragment.ImmersionFragment */
/* loaded from: classes.dex */
public class ImmersionFragment extends BaseFragment implements AbstractC5503w {

    /* renamed from: c */
    private C5504x f23646c = new C5504x(this);

    @Override // com.limit.cache.p341d.AbstractC5503w
    /* renamed from: K */
    public boolean mo7485K() {
        return true;
    }

    @Override // com.limit.cache.p341d.AbstractC5503w
    /* renamed from: h */
    public void mo7484h() {
    }

    @Override // com.limit.cache.p341d.AbstractC5503w
    /* renamed from: m */
    public void mo5584m() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f23646c.m8176a(bundle);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f23646c.m8175b(configuration);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23646c.m8174c(bundle);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f23646c.m8173d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.f23646c.m8172e(z);
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f23646c.m8171f();
    }

    @Override // com.limit.cache.p341d.AbstractC5503w
    /* renamed from: q */
    public void mo5579q() {
    }

    @Override // com.limit.cache.p341d.AbstractC5503w
    /* renamed from: s */
    public void mo7483s() {
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f23646c.m8170g(z);
    }

    @Override // com.limit.cache.p341d.AbstractC5503w
    /* renamed from: y */
    public void mo7482y() {
    }
}
