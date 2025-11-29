package com.gyf.immersionbar.components;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;

/* loaded from: classes4.dex */
public abstract class SimpleImmersionFragment extends Fragment implements AbstractC7524e {

    /* renamed from: a */
    private C7525f f25151a = new C7525f(this);

    @Override // com.gyf.immersionbar.components.AbstractC7524e
    /* renamed from: a */
    public boolean mo44836a() {
        return true;
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f25151a.m44831a(z);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityCreated(@AbstractC0209ag Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f25151a.m44832a(bundle);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f25151a.m44834a();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.f25151a.m44829b(z);
    }

    @Override // android.support.p019v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f25151a.m44833a(configuration);
    }
}
