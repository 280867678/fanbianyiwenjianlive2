package com.slzhibo.library.utils.immersionbar.components;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import p067e.slzhibo.library.utils.immersionbar.components.SimpleImmersionOwner;
import p067e.slzhibo.library.utils.immersionbar.components.SimpleImmersionProxy;

/* loaded from: classes2.dex */
public abstract class SimpleImmersionFragment extends Fragment implements SimpleImmersionOwner {

    /* renamed from: b */
    public SimpleImmersionProxy f9747b = new SimpleImmersionProxy(this);

    @Override // p067e.p304t.p305a.p432i.p435j0.p436q.SimpleImmersionOwner
    /* renamed from: i */
    public boolean mo1361i() {
        return true;
    }

    @Override // android.support.p001v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f9747b.m1358a(bundle);
    }

    @Override // android.support.p001v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f9747b.m1359a(configuration);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f9747b.m1360a();
    }

    @Override // android.support.p001v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.f9747b.m1357a(z);
    }

    @Override // android.support.p001v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f9747b.m1355b(z);
    }
}
