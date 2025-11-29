package com.alipay.sdk.util;

/* renamed from: com.alipay.sdk.util.d */
/* loaded from: classes.dex */
public enum EnumC1486d {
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
    private int f9988q;

    /* renamed from: r */
    private String f9989r;

    EnumC1486d(int i, String str) {
        this.f9988q = i;
        this.f9989r = str;
    }

    /* renamed from: a */
    public final int m28696a() {
        return this.f9988q;
    }

    /* renamed from: b */
    public final String m28694b() {
        return this.f9989r;
    }

    /* renamed from: a */
    public static EnumC1486d m28695a(int i) {
        EnumC1486d[] values;
        for (EnumC1486d dVar : values()) {
            if (dVar.m28696a() == i) {
                return dVar;
            }
        }
        return NONE;
    }
}
