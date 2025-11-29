package com.yanzhenjie.permission.source;

import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import androidx.fragment.app.Fragment;

public class SupportFragmentSource extends Source {
    private Fragment mFragment;

    public SupportFragmentSource(Fragment fragment) {
        this.mFragment = fragment;
    }

    public Context getContext() {
        return this.mFragment.getContext();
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
