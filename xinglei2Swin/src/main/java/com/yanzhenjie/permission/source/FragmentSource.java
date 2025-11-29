package com.yanzhenjie.permission.source;

import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;

public class FragmentSource extends Source {
    private Fragment mFragment;

    public FragmentSource(Fragment fragment) {
        this.mFragment = fragment;
    }

    public Context getContext() {
        return this.mFragment.getActivity();
    }

    public void startActivity(Intent intent) {
        this.mFragment.startActivity(intent);
    }

    public void startActivityForResult(Intent intent, int i) {
        this.mFragment.startActivityForResult(intent, i);
    }

    public boolean isShowRationalePermission(String str) {
        if (VERSION.SDK_INT < 23) {
            return null;
        }
        return this.mFragment.shouldShowRequestPermissionRationale(str);
    }
}
