package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.UMConstant;

/* loaded from: classes.dex */
public class ApplicationLayerUtilAgent {
    public static void wifiChange(Context context) {
        if (FieldManager.allow(UMConstant.f4830T)) {
            ApplicationLayerUtil.m10894d(context);
        }
    }
}
