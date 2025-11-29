package com.hex.wanshiwu.v2.util;

import android.os.Build;

/* renamed from: com.hex.wanshiwu.v2.util.DeviceUtil */
/* loaded from: classes2.dex */
public class DeviceUtil {

    /* renamed from: a */
    public static String f32298a = "";

    /* renamed from: a */
    public static String m8926a() {
        if (!f32298a.isEmpty()) {
            return f32298a;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            f32298a = com.fanchen.imovie.util.DeviceUtil.m31529a();
        }
        if (f32298a.isEmpty()) {
            f32298a = RandomStringGenerator.m8916a(15);
        }
        return f32298a;
    }
}
