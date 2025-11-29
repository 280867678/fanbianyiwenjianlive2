package com.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import p067e.slzhibo.library.utils.immersionbar.RunnableC6001h;

/* loaded from: classes2.dex */
public final class RequestManagerFragment extends Fragment {

    /* renamed from: b */
    public RunnableC6001h f9744b;

    /* renamed from: a */
    public ImmersionBar m13133a(Object obj) {
        if (this.f9744b == null) {
            this.f9744b = new RunnableC6001h(obj);
        }
        return this.f9744b.m1438a();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC6001h hVar = this.f9744b;
        if (hVar != null) {
            hVar.m1435b(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC6001h hVar = this.f9744b;
        if (hVar != null) {
            hVar.m1433c(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC6001h hVar = this.f9744b;
        if (hVar != null) {
            hVar.m1436b();
            this.f9744b = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC6001h hVar = this.f9744b;
        if (hVar != null) {
            hVar.m1434c();
        }
    }

    /* renamed from: a */
    public ImmersionBar m13134a(Activity activity, Dialog dialog) {
        if (this.f9744b == null) {
            this.f9744b = new RunnableC6001h(activity, dialog);
        }
        return this.f9744b.m1438a();
    }
}
