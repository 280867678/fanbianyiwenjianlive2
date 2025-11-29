package com.umeng.commonsdk.internal.utils;

import android.content.Context;

/* loaded from: classes.dex */
public class SDStorageAgent {
    public static String getUmtt(Context context) {
        return SDStorage.m10831a(context);
    }

    public static String getUmtt0(Context context) {
        return SDStorage.m10828b(context);
    }

    public static String getUmtt1(Context context) {
        return SDStorage.m10826c(context);
    }

    public static String getUmtt2(Context context) {
        return SDStorage.m10824d(context);
    }

    public static String getUmtt3(Context context) {
        return SDStorage.m10822e(context);
    }

    public static String getUmtt4(Context context) {
        return SDStorage.m10821f(context);
    }

    public static String getUmtt5(Context context) {
        return SDStorage.m10820g(context);
    }

    public static void saveUmtt(Context context, String str) {
        SDStorage.m10827b(context, str);
    }

    public static void updateUMTT(Context context, String str) {
        SDStorage.m10830a(context, str);
    }
}
