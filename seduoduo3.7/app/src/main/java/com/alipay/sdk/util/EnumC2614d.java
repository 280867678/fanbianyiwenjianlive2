package com.alipay.sdk.util;

/* renamed from: com.alipay.sdk.util.d */
/* loaded from: classes.dex */
public enum EnumC2614d {
    WIFI(0, "WIFI"),
    NETWORK_TYPE_1(1, "unicom2G"),
    NETWORK_TYPE_2(2, "mobile2G"),
    NETWORK_TYPE_4(4, "telecom2G"),
    NETWORK_TYPE_5(5, "telecom3G"),
    NETWORK_TYPE_6(6, "telecom3G"),
    NETWORK_TYPE_12(12, "telecom3G"),
    NETWORK_TYPE_8(8, "unicom3G"),
    NETWORK_TYPE_3(3, "unicom3G"),
    NETWORK_TYPE_13(13, "LTE"),
    NETWORK_TYPE_11(11, "IDEN"),
    NETWORK_TYPE_9(9, "HSUPA"),
    NETWORK_TYPE_10(10, "HSPA"),
    NETWORK_TYPE_15(15, "HSPAP"),
    NETWORK_TYPE_20(20, "5G"),
    NONE(-1, "none");
    

    /* renamed from: r */
    public int f8957r;

    /* renamed from: s */
    public String f8958s;

    EnumC2614d(int i, String str) {
        this.f8957r = i;
        this.f8958s = str;
    }

    /* renamed from: a */
    public static EnumC2614d m35460a(int i) {
        EnumC2614d[] values;
        for (EnumC2614d dVar : values()) {
            if (dVar.m35459c() == i) {
                return dVar;
            }
        }
        return NONE;
    }

    /* renamed from: c */
    public final int m35459c() {
        return this.f8957r;
    }

    /* renamed from: d */
    public final String m35458d() {
        return this.f8958s;
    }
}
