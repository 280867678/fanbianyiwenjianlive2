package com.limit.cache.p342ui.fragment;

import android.content.res.Configuration;
import android.os.Bundle;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.p336d.AbstractC5399s;
import com.limit.cache.p336d.C5400t;

/* renamed from: com.limit.cache.ui.fragment.ImmersionFragment */
/* loaded from: classes.dex */
public class ImmersionFragment extends BaseFragment implements AbstractC5399s {

    /* renamed from: c */
    private C5400t f23259c = new C5400t(this);

    @Override // com.limit.cache.p336d.AbstractC5399s
    /* renamed from: H */
    public boolean mo6879H() {
        return true;
    }

    @Override // com.limit.cache.p336d.AbstractC5399s
    /* renamed from: i */
    public void mo6878i() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f23259c.m7390a(bundle);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f23259c.m7389b(configuration);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23259c.m7388c(bundle);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f23259c.m7387d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.f23259c.m7386e(z);
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f23259c.m7385f();
    }

    @Override // com.limit.cache.p336d.AbstractC5399s
    /* renamed from: q */
    public void mo5497q() {
    }

    @Override // com.limit.cache.p336d.AbstractC5399s
    /* renamed from: r */
    public void mo5495r() {
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f23259c.m7384g(z);
    }

    @Override // com.limit.cache.p336d.AbstractC5399s
    /* renamed from: t */
    public void mo6877t() {
    }

    @Override // com.limit.cache.p336d.AbstractC5399s
    /* renamed from: x */
    public void mo6876x() {
    }
}
