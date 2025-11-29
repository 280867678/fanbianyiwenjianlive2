package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.os.Process;

/* renamed from: com.kuaishou.weapon.p0.ʽᵢ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C0152 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static EnumC0153 f336;

    /* renamed from: com.kuaishou.weapon.p0.ʽᵢ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public enum EnumC0153 {
        UNKNOWN,
        ARMEABI_V7A,
        ARM64_V8A
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static EnumC0153 m1771(Context context) {
        EnumC0153 enumC0153;
        EnumC0153 enumC01532 = f336;
        if (enumC01532 != null) {
            return enumC01532;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (i < 23) {
                if (i >= 21) {
                    try {
                        Class<?> cls = Class.forName("dalvik.system.VMRuntime");
                        f336 = ((Boolean) cls.getDeclaredMethod("is64Bit", new Class[0]).invoke(cls.getDeclaredMethod("getRuntime", new Class[0]).invoke(cls, new Object[0]), new Object[0])).booleanValue() ? EnumC0153.ARM64_V8A : EnumC0153.ARMEABI_V7A;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        try {
                            f336 = context.getApplicationInfo().nativeLibraryDir.contains("arm64") ? EnumC0153.ARM64_V8A : EnumC0153.UNKNOWN;
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            enumC0153 = EnumC0153.UNKNOWN;
                        }
                    }
                }
                return f336;
            } else if (Process.is64Bit()) {
                enumC0153 = EnumC0153.ARM64_V8A;
            }
            f336 = enumC0153;
            return f336;
        }
        enumC0153 = EnumC0153.ARMEABI_V7A;
        f336 = enumC0153;
        return f336;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String m1772(Context context) {
        return m1773(context) ? "arm64-v8a" : "armeabi-v7a";
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static boolean m1773(Context context) {
        return m1771(context) == EnumC0153.ARM64_V8A;
    }
}
