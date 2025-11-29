package com.alipay.sdk.util;

import io.reactivex.annotations.AbstractC17760g;

/* renamed from: com.alipay.sdk.util.d */
/* loaded from: classes2.dex */
public enum EnumC2787d {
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
    NONE(-1, AbstractC17760g.f56392a);
    

    /* renamed from: p */
    private int f5744p;

    /* renamed from: q */
    private String f5745q;

    EnumC2787d(int i, String str) {
        this.f5744p = i;
        this.f5745q = str;
    }

    /* renamed from: a */
    public final int m66584a() {
        return this.f5744p;
    }

    /* renamed from: b */
    public final String m66582b() {
        return this.f5745q;
    }

    /* renamed from: a */
    public static EnumC2787d m66583a(int i) {
        EnumC2787d[] values;
        for (EnumC2787d dVar : values()) {
            if (dVar.m66584a() == i) {
                return dVar;
            }
        }
        return NONE;
    }
}
