package com.wasai.apk.base;

import android.os.Bundle;
import android.support.p025v4.app.Fragment;

/* loaded from: classes2.dex */
public abstract class LazyFragment extends Fragment {
    protected boolean mIsDataLoadCompleted;
    private boolean mIsFirstVisibleToUser = true;
    public boolean mIsViewPrepared;
    public boolean mIsVisibleToUser;

    protected abstract void onFirstVisibleToUser();

    protected void onFragmentNotVisible() {
    }

    @Override // android.support.p025v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.mIsVisibleToUser = z;
        if (z) {
            if (this.mIsFirstVisibleToUser && this.mIsViewPrepared && !this.mIsDataLoadCompleted) {
                this.mIsFirstVisibleToUser = false;
                onFirstVisibleToUser();
            }
        } else if (this.mIsViewPrepared && this.mIsDataLoadCompleted) {
            onFragmentNotVisible();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getUserVisibleHint()) {
            onFirstVisibleToUser();
        }
    }
}
