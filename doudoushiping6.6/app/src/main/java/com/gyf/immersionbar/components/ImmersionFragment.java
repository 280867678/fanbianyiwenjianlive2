package com.gyf.immersionbar.components;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;

/* loaded from: classes4.dex */
public abstract class ImmersionFragment extends Fragment implements AbstractC7521b {

    /* renamed from: a */
    private C7522c f25150a = new C7522c(this);

    @Override // com.gyf.immersionbar.components.AbstractC7521b
    /* renamed from: a */
    public void mo44851a() {
    }

    @Override // com.gyf.immersionbar.components.AbstractC7521b
    /* renamed from: b */
    public void mo44850b() {
    }

    @Override // com.gyf.immersionbar.components.AbstractC7521b
    /* renamed from: c */
    public void mo44849c() {
    }

    @Override // com.gyf.immersionbar.components.AbstractC7521b
    /* renamed from: d */
    public void mo44848d() {
    }

    @Override // com.gyf.immersionbar.components.AbstractC7521b
    /* renamed from: e */
    public boolean mo44847e() {
        return true;
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f25150a.m44842a(z);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f25150a.m44843a(bundle);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityCreated(@AbstractC0209ag Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f25150a.m44840b(bundle);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f25150a.m44845a();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        this.f25150a.m44841b();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f25150a.m44838c();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.f25150a.m44839b(z);
    }

    @Override // android.support.p019v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f25150a.m44844a(configuration);
    }
}
