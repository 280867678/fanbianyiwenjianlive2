package com.niming.framework.base_app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import com.niming.framework.b.d;
import d.a.b;

/* compiled from: FragmentLifecyclesImpl.java */
/* loaded from: classes2.dex */
public class f extends g.b {
    @Override // androidx.fragment.app.g.b
    public void onFragmentActivityCreated(g gVar, Fragment fragment, Bundle bundle) {
        b.e(fragment.toString() + " - onFragmentActivityCreated", new Object[0]);
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentAttached(g gVar, Fragment fragment, Context context) {
        b.e(fragment.toString() + " - onFragmentAttached", new Object[0]);
        if (fragment instanceof com.niming.framework.base.f) {
            com.niming.framework.base.f fVar = (com.niming.framework.base.f) fragment;
        }
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentCreated(g gVar, Fragment fragment, Bundle bundle) {
        b.e(fragment.toString() + " - onFragmentCreated", new Object[0]);
        if ((fragment instanceof com.niming.framework.base.f) && ((com.niming.framework.base.f) fragment).useEventBus()) {
            d.a(fragment);
        }
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentDestroyed(g gVar, Fragment fragment) {
        b.e(fragment.toString() + " - onFragmentDestroyed", new Object[0]);
        if ((fragment instanceof com.niming.framework.base.f) && ((com.niming.framework.base.f) fragment).useEventBus()) {
            d.c(fragment);
        }
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentDetached(g gVar, Fragment fragment) {
        b.e(fragment.toString() + " - onFragmentDetached", new Object[0]);
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentPaused(g gVar, Fragment fragment) {
        b.e(fragment.toString() + " - onFragmentPaused", new Object[0]);
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentResumed(g gVar, Fragment fragment) {
        b.e(fragment.toString() + " - onFragmentResumed", new Object[0]);
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentSaveInstanceState(g gVar, Fragment fragment, Bundle bundle) {
        b.e(fragment.toString() + " - onFragmentSaveInstanceState", new Object[0]);
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentStarted(g gVar, Fragment fragment) {
        b.e(fragment.toString() + " - onFragmentStarted", new Object[0]);
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentStopped(g gVar, Fragment fragment) {
        b.e(fragment.toString() + " - onFragmentStopped", new Object[0]);
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentViewCreated(g gVar, Fragment fragment, View view, Bundle bundle) {
        b.e(fragment.toString() + " - onFragmentViewCreated", new Object[0]);
    }

    @Override // androidx.fragment.app.g.b
    public void onFragmentViewDestroyed(g gVar, Fragment fragment) {
        b.e(fragment.toString() + " - onFragmentViewDestroyed", new Object[0]);
    }
}
