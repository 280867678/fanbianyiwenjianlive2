package com.cjt2325.cameralibrary.p263c;

import android.os.Build;

/* renamed from: com.cjt2325.cameralibrary.c.d */
/* loaded from: classes.dex */
public class DeviceUtil {

    /* renamed from: a */
    private static String[] f14547a = {"hwH60", "hwPE", "hwH30", "hwHol", "hwG750", "hw7D", "hwChe2"};

    /* renamed from: a */
    public static String m10275a() {
        return Build.DEVICE;
    }

    /* renamed from: b */
    public static boolean m10274b() {
        int length = f14547a.length;
        for (int i = 0; i < length; i++) {
            if (f14547a[i].equals(m10275a())) {
                return true;
            }
        }
        return false;
    }
}
