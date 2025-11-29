package com.niming.framework.base_app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.niming.framework.base.IFragment;
import com.niming.framework.p267a.EventUtils;
import p000a.p001a.Timber;

/* renamed from: com.niming.framework.base_app.f */
/* loaded from: classes2.dex */
public class FragmentLifecyclesImpl extends FragmentManager.AbstractC0577b {
    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentAttached(FragmentManager gVar, Fragment fragment, Context context) {
        Timber.m38984d(fragment.toString() + " - onFragmentAttached", new Object[0]);
        if (fragment instanceof IFragment) {
            IFragment eVar = (IFragment) fragment;
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentCreated(FragmentManager gVar, Fragment fragment, Bundle bundle) {
        Timber.m38984d(fragment.toString() + " - onFragmentCreated", new Object[0]);
        if ((fragment instanceof IFragment) && ((IFragment) fragment).mo9712g()) {
            EventUtils.m9792a(fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentViewCreated(FragmentManager gVar, Fragment fragment, View view, Bundle bundle) {
        Timber.m38984d(fragment.toString() + " - onFragmentViewCreated", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentActivityCreated(FragmentManager gVar, Fragment fragment, Bundle bundle) {
        Timber.m38984d(fragment.toString() + " - onFragmentActivityCreated", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentStarted(FragmentManager gVar, Fragment fragment) {
        Timber.m38984d(fragment.toString() + " - onFragmentStarted", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentResumed(FragmentManager gVar, Fragment fragment) {
        Timber.m38984d(fragment.toString() + " - onFragmentResumed", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentPaused(FragmentManager gVar, Fragment fragment) {
        Timber.m38984d(fragment.toString() + " - onFragmentPaused", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentStopped(FragmentManager gVar, Fragment fragment) {
        Timber.m38984d(fragment.toString() + " - onFragmentStopped", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentSaveInstanceState(FragmentManager gVar, Fragment fragment, Bundle bundle) {
        Timber.m38984d(fragment.toString() + " - onFragmentSaveInstanceState", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentViewDestroyed(FragmentManager gVar, Fragment fragment) {
        Timber.m38984d(fragment.toString() + " - onFragmentViewDestroyed", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentDestroyed(FragmentManager gVar, Fragment fragment) {
        Timber.m38984d(fragment.toString() + " - onFragmentDestroyed", new Object[0]);
        if ((fragment instanceof IFragment) && ((IFragment) fragment).mo9712g()) {
            EventUtils.m9791b(fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC0577b
    public void onFragmentDetached(FragmentManager gVar, Fragment fragment) {
        Timber.m38984d(fragment.toString() + " - onFragmentDetached", new Object[0]);
    }
}
