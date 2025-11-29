package com.gyf.immersionbar;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private RunnableC5066j f19644a;

    /* renamed from: I */
    public C5062h mo18400I(Object obj) {
        if (this.f19644a == null) {
            this.f19644a = new RunnableC5066j(obj);
        }
        return this.f19644a.mo18465b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC5066j runnableC5066j = this.f19644a;
        if (runnableC5066j != null) {
            runnableC5066j.mo18466c(getResources().getConfiguration());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC5066j runnableC5066j = this.f19644a;
        if (runnableC5066j != null) {
            runnableC5066j.mo18467d(configuration);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC5066j runnableC5066j = this.f19644a;
        if (runnableC5066j != null) {
            runnableC5066j.mo18468e();
            this.f19644a = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC5066j runnableC5066j = this.f19644a;
        if (runnableC5066j != null) {
            runnableC5066j.mo18469f();
        }
    }
}
