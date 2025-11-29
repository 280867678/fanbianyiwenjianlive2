package com.gyf.immersionbar;

import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;

/* renamed from: com.gyf.immersionbar.r */
/* loaded from: classes.dex */
public final class FragmentC5174r extends Fragment {

    /* renamed from: a */
    private RunnableC5164j f19949a;

    /* renamed from: a */
    public C5160h m9253a(Object obj) {
        if (this.f19949a == null) {
            this.f19949a = new RunnableC5164j(obj);
        }
        return this.f19949a.m9288b();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC5164j runnableC5164j = this.f19949a;
        if (runnableC5164j != null) {
            runnableC5164j.m9287c(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC5164j runnableC5164j = this.f19949a;
        if (runnableC5164j != null) {
            runnableC5164j.m9286d(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC5164j runnableC5164j = this.f19949a;
        if (runnableC5164j != null) {
            runnableC5164j.m9285e();
            this.f19949a = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC5164j runnableC5164j = this.f19949a;
        if (runnableC5164j != null) {
            runnableC5164j.m9284f();
        }
    }
}
