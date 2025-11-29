package com.gyf.immersionbar;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import p067e.p248k.p249a.ImmersionBar;
import p067e.p248k.p249a.ImmersionDelegate;

/* loaded from: classes.dex */
public final class SupportRequestManagerFragment extends Fragment {

    /* renamed from: b */
    public ImmersionDelegate f3863b;

    /* renamed from: a */
    public ImmersionBar m18793a(Object obj) {
        if (this.f3863b == null) {
            this.f3863b = new ImmersionDelegate(obj);
        }
        return this.f3863b.m5041a();
    }

    @Override // android.support.p001v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        ImmersionDelegate iVar = this.f3863b;
        if (iVar != null) {
            iVar.m5038b(getResources().getConfiguration());
        }
    }

    @Override // android.support.p001v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ImmersionDelegate iVar = this.f3863b;
        if (iVar != null) {
            iVar.m5036c(configuration);
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ImmersionDelegate iVar = this.f3863b;
        if (iVar != null) {
            iVar.m5039b();
            this.f3863b = null;
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        ImmersionDelegate iVar = this.f3863b;
        if (iVar != null) {
            iVar.m5037c();
        }
    }
}
