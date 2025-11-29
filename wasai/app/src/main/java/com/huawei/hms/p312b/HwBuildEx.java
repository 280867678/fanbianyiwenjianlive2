package com.huawei.hms.p312b;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.huawei.hms.b.a */
/* loaded from: classes.dex */
public class HwBuildEx {

    /* compiled from: HwBuildEx.java */
    /* renamed from: com.huawei.hms.b.a$a */
    /* loaded from: classes.dex */
    public static class C3230a {

        /* renamed from: a */
        public static final int f15394a = HwBuildEx.m9286a("ro.build.hw_emui_api_level", 0);
    }

    /* renamed from: a */
    public static int m9286a(String str, int i) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return ((Integer) cls.getDeclaredMethod("getInt", String.class, Integer.TYPE).invoke(cls, str, Integer.valueOf(i))).intValue();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            Log.e("HwBuildEx", "An exception occurred while reading: EMUI_SDK_INT");
            return i;
        }
    }
}
