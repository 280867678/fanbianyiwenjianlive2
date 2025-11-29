package com.tencent.qmsp.sdk.p057u;

import android.app.Activity;
import android.content.Context;
import com.tencent.qmsp.sdk.app.QmspSDK;
import com.tencent.qmsp.sdk.base.C3505e;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.u.U */
/* loaded from: classes2.dex */
public class C3633U {
    public static final String BEACON_ID_VERSION = "4.1";
    public static final String COMMIT_HASH = "f6221d5fb903924aa6bc0b9653415e4316318839";

    static {
        try {
            System.loadLibrary("qmp");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static native String m12001a(Context context, int i, Activity activity, String str);

    /* renamed from: c */
    public static native String[] m12000c(int i);

    public static void clearContent(Context context) {
        C3505e.m12332a(context);
    }

    public static void getOAID(IVendorCallback iVendorCallback) {
        new C3505e().m12329a(iVendorCallback);
    }

    public static String getOAIDSync(Context context) {
        return C3505e.m12331a(context, (String) null, 0);
    }

    public static boolean getSDKIsAlive() {
        return QmspSDK.getSDKIsAlive();
    }

    public static void init_o(Context context, boolean z, boolean z2) {
        C3505e.m12330a(context, z, z2);
    }

    public static void setUserID(String str) {
        AbstractC6080a.setmUid(str);
    }

    public static int startQ(Context context, String str, String str2, String str3, String str4, boolean z) {
        QmspSDK.setLogcat(z);
        return QmspSDK.startQmsp(context, str, str2, str3, str4);
    }

    public static void stopQ() {
        QmspSDK.stopQmsp();
    }
}
