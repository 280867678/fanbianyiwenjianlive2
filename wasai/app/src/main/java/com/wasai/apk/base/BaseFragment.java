package com.wasai.apk.base;

import android.os.Bundle;
import android.support.p025v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public abstract class BaseFragment extends LazyFragment {
    protected boolean isParentShowed;
    protected boolean isResume;
    protected boolean isSelected;
    public BaseActivity mContext;

    protected abstract int initLayout();

    protected void initView(View view, Bundle bundle) {
    }

    protected void onFirstVisible() {
    }

    protected void showChanged(boolean z) {
    }

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mContext = (BaseActivity) getActivity();
        View inflate = LayoutInflater.from(getContext()).inflate(initLayout(), viewGroup, false);
        initView(inflate, bundle);
        this.mIsViewPrepared = true;
        return inflate;
    }

    @Override // com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Fragment parentFragment = getParentFragment();
        this.isParentShowed = parentFragment == null;
        if (this.isParentShowed) {
            return;
        }
        if (parentFragment instanceof BaseFragment) {
            this.isParentShowed = ((BaseFragment) parentFragment).isShowing();
        } else {
            this.isParentShowed = parentFragment.isVisible();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends View> T findViewById(int i) {
        if (getView() == null) {
            return null;
        }
        return (T) getView().findViewById(i);
    }

    @Override // com.wasai.apk.base.LazyFragment
    protected void onFirstVisibleToUser() {
        onFirstVisible();
        this.mIsDataLoadCompleted = true;
    }

    @Override // android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        setShowed(this.isParentShowed, this.isSelected, true);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onPause() {
        super.onPause();
        setShowed(this.isParentShowed, this.isSelected, false);
    }

    public final void setParentSelected(boolean z) {
        setShowed(z, this.isSelected, this.isResume);
    }

    public final void setSelected(boolean z) {
        setShowed(this.isParentShowed, z, this.isResume);
    }

    public final void setShowed(boolean z, boolean z2, boolean z3) {
        boolean z4 = true;
        if ((this.isSelected && this.isParentShowed && this.isResume) == (z && z2 && z3)) {
            z4 = false;
        }
        this.isParentShowed = z;
        this.isSelected = z2;
        this.isResume = z3;
        if (z4) {
            if (isAdded()) {
                for (Fragment fVar : getChildFragmentManager().mo24664d()) {
                    if (fVar instanceof BaseFragment) {
                        ((BaseFragment) fVar).setParentSelected(isShowing());
                    }
                }
            }
            showChanged(isShowing());
        }
    }

    public final boolean isShowing() {
        return this.isParentShowed && this.isSelected && this.isResume;
    }
}
