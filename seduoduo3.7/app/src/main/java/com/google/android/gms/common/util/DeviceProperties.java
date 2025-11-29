package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public final class DeviceProperties {

    /* renamed from: a */
    public static Boolean f20081a;

    /* renamed from: b */
    public static Boolean f20082b;

    /* renamed from: c */
    public static Boolean f20083c;

    @KeepForSdk
    @TargetApi(21)
    /* renamed from: a */
    public static boolean m24752a(Context context) {
        if (f20082b == null) {
            f20082b = Boolean.valueOf(PlatformVersion.m24741e() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f20082b.booleanValue();
    }

    @KeepForSdk
    @TargetApi(20)
    /* renamed from: b */
    public static boolean m24751b(Context context) {
        if (f20081a == null) {
            f20081a = Boolean.valueOf(PlatformVersion.m24742d() && context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return f20081a.booleanValue();
    }

    @KeepForSdk
    @TargetApi(26)
    /* renamed from: c */
    public static boolean m24750c(Context context) {
        if (!m24751b(context)) {
            return false;
        }
        if (PlatformVersion.m24740f()) {
            return m24752a(context) && !PlatformVersion.m24739g();
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m24749d(Context context) {
        if (f20083c == null) {
            f20083c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
        }
        return f20083c.booleanValue();
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m24753a() {
        return "user".equals(Build.TYPE);
    }
}
