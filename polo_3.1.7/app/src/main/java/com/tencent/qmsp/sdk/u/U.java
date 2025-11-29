package com.tencent.qmsp.sdk.u;

import android.app.Activity;
import android.content.Context;
import com.tencent.qmsp.sdk.app.QmspSDK;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.base.e;
import e.u.d.a.a.a;

/* loaded from: classes2.dex */
public class U {
    public static final String BEACON_ID_VERSION = "4.1";
    public static final String COMMIT_HASH = "f6221d5fb903924aa6bc0b9653415e4316318839";

    static {
        try {
            System.loadLibrary("qmp");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static native String a(Context context, int i2, Activity activity, String str);

    public static native String[] c(int i2);

    public static void clearContent(Context context) {
        e.a(context);
    }

    public static void getOAID(IVendorCallback iVendorCallback) {
        new e().a(iVendorCallback);
    }

    public static String getOAIDSync(Context context) {
        return e.a(context, (String) null, 0);
    }

    public static boolean getSDKIsAlive() {
        return QmspSDK.getSDKIsAlive();
    }

    public static void init_o(Context context, boolean z, boolean z2) {
        e.a(context, z, z2);
    }

    public static void setUserID(String str) {
        a.setmUid(str);
    }

    public static int startQ(Context context, String str, String str2, String str3, String str4, boolean z) {
        QmspSDK.setLogcat(z);
        return QmspSDK.startQmsp(context, str, str2, str3, str4);
    }

    public static void stopQ() {
        QmspSDK.stopQmsp();
    }
}
