package com.yanzhenjie.permission;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes6.dex */
public final class PermissionActivity extends Activity {
    static final String KEY_INPUT_PERMISSIONS = "KEY_INPUT_PERMISSIONS";
    private static PermissionListener mPermissionListener;
    private static RationaleListener mRationaleListener;

    /* loaded from: classes6.dex */
    interface PermissionListener {
        void onRequestPermissionsResult(String[] strArr, int[] iArr);
    }

    /* loaded from: classes6.dex */
    interface RationaleListener {
        void onRationaleResult(boolean z);
    }

    public static void setRationaleListener(RationaleListener rationaleListener) {
        mRationaleListener = rationaleListener;
    }

    public static void setPermissionListener(PermissionListener permissionListener) {
        mPermissionListener = permissionListener;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String[] stringArrayExtra = getIntent().getStringArrayExtra(KEY_INPUT_PERMISSIONS);
        if (stringArrayExtra == null) {
            finish();
        } else if (mRationaleListener != null) {
            boolean z = false;
            for (String str : stringArrayExtra) {
                z = shouldShowRequestPermissionRationale(str);
                if (z) {
                    break;
                }
            }
            mRationaleListener.onRationaleResult(z);
            mRationaleListener = null;
            finish();
        } else if (mPermissionListener != null) {
            requestPermissions(stringArrayExtra, 1);
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PermissionListener permissionListener = mPermissionListener;
        if (permissionListener != null) {
            permissionListener.onRequestPermissionsResult(strArr, iArr);
        }
        mPermissionListener = null;
        finish();
    }
}
