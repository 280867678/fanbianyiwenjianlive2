package com.slzhibo.library.utils.permission;

import android.os.Build.VERSION;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.slzhibo.library.utils.permission.request.PermissionBuilder;
import com.slzhibo.library.utils.permission.request.RequestBackgroundLocationPermission;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PermissionCollection {
    private static final String TAG = "PermissionCollection";
    private FragmentActivity activity;
    private Fragment fragment;

    public PermissionCollection(FragmentActivity fragmentActivity) {
        this.activity = fragmentActivity;
    }

    public PermissionCollection(Fragment fragment) {
        this.fragment = fragment;
    }

    public PermissionBuilder permissions(String... strArr) {
        return permissions(new ArrayList(Arrays.asList(strArr)));
    }

    public PermissionBuilder permissions(List<String> list) {
        boolean z;
        Set hashSet = new HashSet(list);
        Set hashSet2 = new HashSet();
        list = RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION;
        if (hashSet.contains(list)) {
            int i = VERSION.SDK_INT;
            Fragment fragment = this.fragment;
            int i2;
            if (fragment == null || fragment.getContext() == null) {
                i2 = this.activity.getApplicationInfo().targetSdkVersion;
            } else {
                i2 = this.fragment.getContext().getApplicationInfo().targetSdkVersion;
            }
            if (i >= 30 && r1 >= 30) {
                hashSet.remove(list);
                z = true;
                return new PermissionBuilder(this.activity, this.fragment, hashSet, z, hashSet2);
            } else if (i < 29) {
                hashSet.remove(list);
                hashSet2.add(list);
            }
        }
        z = false;
        return new PermissionBuilder(this.activity, this.fragment, hashSet, z, hashSet2);
    }
}
