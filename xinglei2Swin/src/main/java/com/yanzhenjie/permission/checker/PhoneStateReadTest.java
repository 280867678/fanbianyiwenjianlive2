package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

class PhoneStateReadTest implements PermissionTest {
    private Context mContext;

    PhoneStateReadTest(Context context) {
        this.mContext = context;
    }

    public boolean test() throws Throwable {
        boolean z = true;
        if (!this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            return true;
        }
        TelephonyManager telephonyManager = (TelephonyManager) this.mContext.getSystemService("phone");
        if (telephonyManager.getPhoneType() != 0 && TextUtils.isEmpty(telephonyManager.getDeviceId())) {
            if (TextUtils.isEmpty(telephonyManager.getSubscriberId())) {
                z = false;
            }
        }
        return z;
    }
}
