package com.gyf.immersionbar;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private RunnableC5091j f19657a;

    /* renamed from: I */
    public C5087h m8483I(Object obj) {
        if (this.f19657a == null) {
            this.f19657a = new RunnableC5091j(obj);
        }
        return this.f19657a.m8378b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC5091j runnableC5091j = this.f19657a;
        if (runnableC5091j != null) {
            runnableC5091j.m8377c(getResources().getConfiguration());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC5091j runnableC5091j = this.f19657a;
        if (runnableC5091j != null) {
            runnableC5091j.m8376d(configuration);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC5091j runnableC5091j = this.f19657a;
        if (runnableC5091j != null) {
            runnableC5091j.m8375e();
            this.f19657a = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC5091j runnableC5091j = this.f19657a;
        if (runnableC5091j != null) {
            runnableC5091j.m8374f();
        }
    }
}
