package com.jess.arms.base.delegate;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.jess.arms.integration.EventBusManager;
import com.jess.arms.utils.ArmsUtils;
import timber.log.Timber;

public class FragmentDelegateImpl implements FragmentDelegate {
    private IFragment iFragment;
    private Fragment mFragment;
    private FragmentManager mFragmentManager;
    private Unbinder mUnbinder;

    public void onActivityCreate(@Nullable Bundle bundle) {
    }

    public void onAttach(@NonNull Context context) {
    }

    public void onDetach() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public FragmentDelegateImpl(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        this.mFragmentManager = fragmentManager;
        this.mFragment = fragment;
        this.iFragment = (IFragment) fragment;
    }

    public void onCreate(@Nullable Bundle bundle) {
        if (this.iFragment.useEventBus() != null) {
            EventBusManager.getInstance().register(this.mFragment);
        }
        this.iFragment.setupFragmentComponent(ArmsUtils.obtainAppComponentFromContext(this.mFragment.getActivity()));
    }

    public void onCreateView(@Nullable View view, @Nullable Bundle bundle) {
        if (view != null) {
            this.mUnbinder = ButterKnife.bind(this.mFragment, view);
        }
    }

    public void onDestroyView() {
        Unbinder unbinder = this.mUnbinder;
        if (unbinder != null && unbinder != Unbinder.EMPTY) {
            try {
                unbinder.unbind();
            } catch (IllegalStateException e) {
                e.printStackTrace();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onDestroyView: ");
                stringBuilder.append(e.getMessage());
                Timber.w(stringBuilder.toString(), new Object[0]);
            }
        }
    }

    public void onDestroy() {
        IFragment iFragment = this.iFragment;
        if (iFragment != null && iFragment.useEventBus()) {
            EventBusManager.getInstance().unregister(this.mFragment);
        }
        this.mUnbinder = null;
        this.mFragmentManager = null;
        this.mFragment = null;
        this.iFragment = null;
    }

    public boolean isAdded() {
        Fragment fragment = this.mFragment;
        return fragment != null && fragment.isAdded();
    }
}
