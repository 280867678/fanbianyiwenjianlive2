package com.gyf.immersionbar;

import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import p067e.p248k.p249a.ImmersionBar;
import p067e.p248k.p249a.ImmersionDelegate;

/* loaded from: classes.dex */
public final class RequestManagerFragment extends Fragment {

    /* renamed from: b */
    public ImmersionDelegate f3862b;

    /* renamed from: a */
    public ImmersionBar m18794a(Object obj) {
        if (this.f3862b == null) {
            this.f3862b = new ImmersionDelegate(obj);
        }
        return this.f3862b.m5041a();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        ImmersionDelegate iVar = this.f3862b;
        if (iVar != null) {
            iVar.m5038b(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ImmersionDelegate iVar = this.f3862b;
        if (iVar != null) {
            iVar.m5036c(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ImmersionDelegate iVar = this.f3862b;
        if (iVar != null) {
            iVar.m5039b();
            this.f3862b = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        ImmersionDelegate iVar = this.f3862b;
        if (iVar != null) {
            iVar.m5037c();
        }
    }
}
