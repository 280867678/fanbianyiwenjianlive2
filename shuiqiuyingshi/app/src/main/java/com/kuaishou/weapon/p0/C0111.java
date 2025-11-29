package com.kuaishou.weapon.p0;

/* renamed from: com.kuaishou.weapon.p0.ʼᵎ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0111 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static volatile boolean f129 = false;

    /* renamed from: ʼ  reason: contains not printable characters */
    public static volatile boolean f130 = true;

    static {
        try {
            f129 = ((Boolean) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("is64Bit", new Class[0]).invoke(Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getRuntime", new Class[0]).invoke(null, new Object[0]), new Object[0])).booleanValue();
        } catch (Exception unused) {
            f129 = false;
        }
        f130 = System.getProperty("java.vm.version").startsWith("2");
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m1603() {
        return f129;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static boolean m1604() {
        return f130;
    }
}
