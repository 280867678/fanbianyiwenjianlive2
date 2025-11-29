package com.alipay.sdk.util;

/* renamed from: com.alipay.sdk.util.d */
/* loaded from: classes.dex */
public enum EnumC1698d {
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
    

    /* renamed from: q */
    private int f11518q;

    /* renamed from: r */
    private String f11519r;

    EnumC1698d(int i, String str) {
        this.f11518q = i;
        this.f11519r = str;
    }

    /* renamed from: a */
    public final int m32540a() {
        return this.f11518q;
    }

    /* renamed from: b */
    public final String m32538b() {
        return this.f11519r;
    }

    /* renamed from: a */
    public static EnumC1698d m32539a(int i) {
        EnumC1698d[] values;
        for (EnumC1698d dVar : values()) {
            if (dVar.m32540a() == i) {
                return dVar;
            }
        }
        return NONE;
    }
}
