package com.umeng.tunnel;

import android.content.Context;
import android.util.Log;
import java.util.Map;

/* loaded from: classes2.dex */
public class UMChannelAgent {
    private static final String TAG = "UMChannelAgent";
    private static final String UMENG_VCHANNEL = "com.umeng.commonsdk.vchannel.Sender";
    private static boolean vChannelReady = false;

    static {
        try {
            Class.forName(UMENG_VCHANNEL);
            vChannelReady = true;
        } catch (Throwable unused) {
        }
    }

    public static boolean init() {
        if (!vChannelReady) {
            Log.e(TAG, "--->>> Umeng tunnel module depends on common library, please integrate common first.");
        }
        return vChannelReady;
    }

    public static void onDebugEvent(Context context, String str, Map<String, Object> map) {
        reflectOnEvent(context, str, map);
    }

    private static void reflectOnEvent(Context context, String str, Map<String, Object> map) {
        String str2;
        try {
            Class.forName(UMENG_VCHANNEL).getMethod("onEvent", Context.class, String.class, Map.class).invoke(null, context, str, map);
        } catch (ClassNotFoundException unused) {
            str2 = "--->>> Can not find class com.umeng.commonsdk.vchannel.sender .";
            Log.e(TAG, str2);
        } catch (NoSuchMethodException unused2) {
            str2 = "--->>> Can not find method onEvent .";
            Log.e(TAG, str2);
        } catch (SecurityException unused3) {
            str2 = "--->>> Security exception is thrown when we find onEvent method !";
            Log.e(TAG, str2);
        } catch (Exception unused4) {
            str2 = "--->>> Exception is thrown when onEvent method is called !";
            Log.e(TAG, str2);
        }
    }

    private static void reflectSetCustomHeader(Map<String, String> map) {
        String str;
        try {
            Class.forName(UMENG_VCHANNEL).getMethod("setCustomHeader", Map.class).invoke(null, map);
        } catch (ClassNotFoundException unused) {
            str = "--->>> Can not find class com.umeng.commonsdk.vchannel.sender .";
            Log.e(TAG, str);
        } catch (NoSuchMethodException unused2) {
            str = "--->>> Can not find method setCustomHeader .";
            Log.e(TAG, str);
        } catch (SecurityException unused3) {
            str = "--->>> Security exception is thrown when we find setCustomHeader method !";
            Log.e(TAG, str);
        } catch (Exception unused4) {
            str = "--->>> Exception is thrown when setCustomHeader method is called !";
            Log.e(TAG, str);
        }
    }

    public static void setCustomHeader(Map<String, String> map) {
        reflectSetCustomHeader(map);
    }
}
