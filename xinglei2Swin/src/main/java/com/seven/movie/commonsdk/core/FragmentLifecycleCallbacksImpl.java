package com.seven.movie.commonsdk.core;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import timber.log.Timber;

public class FragmentLifecycleCallbacksImpl extends FragmentLifecycleCallbacks {
    public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentAttached");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentCreated");
        Timber.i(fragmentManager.toString(), new Object[null]);
        fragment.setRetainInstance(true);
    }

    public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentViewCreated");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentActivityCreated");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentStarted");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentResumed");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentPaused");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentStopped");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentSaveInstanceState");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentViewDestroyed");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentDestroyed");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }

    public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = new StringBuilder();
        fragmentManager.append(fragment.toString());
        fragmentManager.append(" - onFragmentDetached");
        Timber.i(fragmentManager.toString(), new Object[null]);
    }
}
