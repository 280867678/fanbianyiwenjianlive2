package com.gyf.immersionbar;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import e.k.a.g;
import e.k.a.i;

/* loaded from: classes.dex */
public final class SupportRequestManagerFragment extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public i f2742b;

    public g a(Object obj) {
        if (this.f2742b == null) {
            this.f2742b = new i(obj);
        }
        return this.f2742b.a();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        i iVar = this.f2742b;
        if (iVar != null) {
            iVar.b(getResources().getConfiguration());
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i iVar = this.f2742b;
        if (iVar != null) {
            iVar.c(configuration);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        i iVar = this.f2742b;
        if (iVar != null) {
            iVar.b();
            this.f2742b = null;
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        i iVar = this.f2742b;
        if (iVar != null) {
            iVar.c();
        }
    }
}
