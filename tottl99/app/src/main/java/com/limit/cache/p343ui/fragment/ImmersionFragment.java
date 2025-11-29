package com.limit.cache.p343ui.fragment;

import android.content.res.Configuration;
import android.os.Bundle;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.p337d.AbstractC5374s;
import com.limit.cache.p337d.C5375t;

/* renamed from: com.limit.cache.ui.fragment.ImmersionFragment */
/* loaded from: classes.dex */
public class ImmersionFragment extends BaseFragment implements AbstractC5374s {

    /* renamed from: c */
    private C5375t f21107c = new C5375t(this);

    @Override // com.limit.cache.p337d.AbstractC5374s
    /* renamed from: H */
    public boolean mo20853H() {
        return true;
    }

    @Override // com.limit.cache.p337d.AbstractC5374s
    /* renamed from: i */
    public void mo20854i() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f21107c.mo20859a(bundle);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f21107c.mo20860b(configuration);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f21107c.mo20861c(bundle);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f21107c.mo20862d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.f21107c.mo20863e(z);
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f21107c.mo20864f();
    }

    @Override // com.limit.cache.p337d.AbstractC5374s
    /* renamed from: q */
    public void mo20855q() {
    }

    @Override // com.limit.cache.p337d.AbstractC5374s
    /* renamed from: r */
    public void mo20856r() {
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f21107c.mo20865g(z);
    }

    @Override // com.limit.cache.p337d.AbstractC5374s
    /* renamed from: t */
    public void mo20857t() {
    }

    @Override // com.limit.cache.p337d.AbstractC5374s
    /* renamed from: x */
    public void mo20858x() {
    }
}
