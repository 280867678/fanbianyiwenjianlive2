package com.umeng.commonsdk.framework;

import android.content.Context;

/* loaded from: classes.dex */
public class UMWorkDispatch {
    public static void Quit() {
        UMWorkDispatchImpl.m10946a();
    }

    public static boolean eventHasExist(int i) {
        return UMWorkDispatchImpl.m10945a(i);
    }

    public static void registerConnStateObserver(UMSenderStateNotify uMSenderStateNotify) {
        UMWorkDispatchImpl.m10941a(uMSenderStateNotify);
    }

    public static void sendEvent(Context context, int i, UMLogDataProtocol uMLogDataProtocol, Object obj) {
        UMWorkDispatchImpl.m10943a(context, i, uMLogDataProtocol, obj);
    }
}
