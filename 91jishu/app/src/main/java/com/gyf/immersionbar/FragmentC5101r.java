package com.gyf.immersionbar;

import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;

/* renamed from: com.gyf.immersionbar.r */
/* loaded from: classes.dex */
public final class FragmentC5101r extends Fragment {

    /* renamed from: a */
    private RunnableC5091j f19776a;

    /* renamed from: a */
    public C5087h m8343a(Object obj) {
        if (this.f19776a == null) {
            this.f19776a = new RunnableC5091j(obj);
        }
        return this.f19776a.m8378b();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC5091j runnableC5091j = this.f19776a;
        if (runnableC5091j != null) {
            runnableC5091j.m8377c(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC5091j runnableC5091j = this.f19776a;
        if (runnableC5091j != null) {
            runnableC5091j.m8376d(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC5091j runnableC5091j = this.f19776a;
        if (runnableC5091j != null) {
            runnableC5091j.m8375e();
            this.f19776a = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC5091j runnableC5091j = this.f19776a;
        if (runnableC5091j != null) {
            runnableC5091j.m8374f();
        }
    }
}
