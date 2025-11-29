package com.slzhibo.library.utils.immersionbar.components;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import p067e.slzhibo.library.utils.immersionbar.components.ImmersionOwner;
import p067e.slzhibo.library.utils.immersionbar.components.ImmersionProxy;

/* loaded from: classes2.dex */
public abstract class ImmersionFragment extends Fragment implements ImmersionOwner {

    /* renamed from: b */
    public ImmersionProxy f9746b = new ImmersionProxy(this);

    @Override // p067e.p304t.p305a.p432i.p435j0.p436q.ImmersionOwner
    /* renamed from: i */
    public boolean mo1375i() {
        return true;
    }

    @Override // p067e.p304t.p305a.p432i.p435j0.p436q.ImmersionOwner
    /* renamed from: k */
    public void mo1374k() {
    }

    @Override // p067e.p304t.p305a.p432i.p435j0.p436q.ImmersionOwner
    /* renamed from: m */
    public void mo1373m() {
    }

    @Override // p067e.p304t.p305a.p432i.p435j0.p436q.ImmersionOwner
    /* renamed from: o */
    public void mo1372o() {
    }

    @Override // android.support.p001v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f9746b.m1368a(bundle);
    }

    @Override // android.support.p001v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f9746b.m1369a(configuration);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f9746b.m1365b(bundle);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f9746b.m1370a();
    }

    @Override // android.support.p001v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.f9746b.m1367a(z);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        this.f9746b.m1366b();
    }

    @Override // android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f9746b.m1363c();
    }

    @Override // p067e.p304t.p305a.p432i.p435j0.p436q.ImmersionOwner
    /* renamed from: p */
    public void mo1371p() {
    }

    @Override // android.support.p001v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f9746b.m1364b(z);
    }
}
