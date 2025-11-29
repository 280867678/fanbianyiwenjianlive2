package com.facebook.stetho.common.android;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.app.FragmentManager;
import com.facebook.stetho.common.android.FragmentCompatFramework.FragmentAccessorFrameworkHoneycomb;
import javax.annotation.Nullable;

@TargetApi(17)
class FragmentCompatFramework$FragmentAccessorFrameworkJellyBean extends FragmentAccessorFrameworkHoneycomb {
    private FragmentCompatFramework$FragmentAccessorFrameworkJellyBean() {
        super(null);
    }

    @Nullable
    public FragmentManager getChildFragmentManager(Fragment fragment) {
        return fragment.getChildFragmentManager();
    }
}
