package com.gyf.immersionbar;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class SupportRequestManagerFragment extends Fragment {

    /* renamed from: a */
    private RunnableC5164j f19830a;

    /* renamed from: L */
    public C5160h m9393L(Object obj) {
        if (this.f19830a == null) {
            this.f19830a = new RunnableC5164j(obj);
        }
        return this.f19830a.m9288b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC5164j runnableC5164j = this.f19830a;
        if (runnableC5164j != null) {
            runnableC5164j.m9287c(getResources().getConfiguration());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC5164j runnableC5164j = this.f19830a;
        if (runnableC5164j != null) {
            runnableC5164j.m9286d(configuration);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC5164j runnableC5164j = this.f19830a;
        if (runnableC5164j != null) {
            runnableC5164j.m9285e();
            this.f19830a = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC5164j runnableC5164j = this.f19830a;
        if (runnableC5164j != null) {
            runnableC5164j.m9284f();
        }
    }
}
