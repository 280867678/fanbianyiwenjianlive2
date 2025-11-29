package com.tencent.qcloud.core.util;

import android.content.Context;

/* loaded from: classes2.dex */
public class ContextHolder {
    public static Context appContext;

    public static Context getAppContext() {
        return appContext;
    }

    public static void setContext(Context context) {
        appContext = context.getApplicationContext();
    }
}
