package com.jess.arms.integration;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.jess.arms.base.delegate.FragmentDelegate;
import com.jess.arms.base.delegate.FragmentDelegateImpl;
import com.jess.arms.base.delegate.IFragment;
import com.jess.arms.integration.cache.Cache;
import com.jess.arms.integration.cache.IntelligentCache;
import com.jess.arms.utils.Preconditions;
import javax.inject.Singleton;

@Singleton
public class FragmentLifecycle extends FragmentLifecycleCallbacks {
    public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        if (fragment instanceof IFragment) {
            FragmentDelegate fetchFragmentDelegate = fetchFragmentDelegate(fragment);
            if (fetchFragmentDelegate == null || !fetchFragmentDelegate.isAdded()) {
                Cache cacheFromFragment = getCacheFromFragment((IFragment) fragment);
                FragmentDelegateImpl fragmentDelegateImpl = new FragmentDelegateImpl(fragmentManager, fragment);
                cacheFromFragment.put(IntelligentCache.getKeyOfKeep(FragmentDelegate.FRAGMENT_DELEGATE), fragmentDelegateImpl);
                fetchFragmentDelegate = fragmentDelegateImpl;
            }
            fetchFragmentDelegate.onAttach(context);
        }
    }

    public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onCreate(bundle);
        }
    }

    public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onCreateView(view, bundle);
        }
    }

    public void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onActivityCreate(bundle);
        }
    }

    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onStart();
        }
    }

    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onResume();
        }
    }

    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onPause();
        }
    }

    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onStop();
        }
    }

    public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onSaveInstanceState(bundle);
        }
    }

    public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onDestroyView();
        }
    }

    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onDestroy();
        }
    }

    public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        fragmentManager = fetchFragmentDelegate(fragment);
        if (fragmentManager != null) {
            fragmentManager.onDetach();
        }
    }

    private FragmentDelegate fetchFragmentDelegate(Fragment fragment) {
        return fragment instanceof IFragment ? (FragmentDelegate) getCacheFromFragment((IFragment) fragment).get(IntelligentCache.getKeyOfKeep(FragmentDelegate.FRAGMENT_DELEGATE)) : null;
    }

    @NonNull
    private Cache<String, Object> getCacheFromFragment(IFragment iFragment) {
        iFragment = iFragment.provideCache();
        Preconditions.checkNotNull(iFragment, "%s cannot be null on Fragment", new Object[]{Cache.class.getName()});
        return iFragment;
    }
}
