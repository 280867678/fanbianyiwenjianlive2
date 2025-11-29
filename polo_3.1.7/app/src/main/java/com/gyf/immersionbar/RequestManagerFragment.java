package com.gyf.immersionbar;

import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import e.k.a.g;
import e.k.a.i;

/* loaded from: classes.dex */
public final class RequestManagerFragment extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public i f2741b;

    public g a(Object obj) {
        if (this.f2741b == null) {
            this.f2741b = new i(obj);
        }
        return this.f2741b.a();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        i iVar = this.f2741b;
        if (iVar != null) {
            iVar.b(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i iVar = this.f2741b;
        if (iVar != null) {
            iVar.c(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        i iVar = this.f2741b;
        if (iVar != null) {
            iVar.b();
            this.f2741b = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        i iVar = this.f2741b;
        if (iVar != null) {
            iVar.c();
        }
    }
}
