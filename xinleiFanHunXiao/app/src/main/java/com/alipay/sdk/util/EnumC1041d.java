package com.alipay.sdk.util;

import io.reactivex.annotations.SchedulerSupport;

/* renamed from: com.alipay.sdk.util.d */
/* loaded from: classes.dex */
public enum EnumC1041d {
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
    NONE(-1, SchedulerSupport.NONE);
    

    /* renamed from: p */
    private int f631p;

    /* renamed from: q */
    private String f632q;

    EnumC1041d(int i, String str) {
        this.f631p = i;
        this.f632q = str;
    }

    /* renamed from: a */
    public final int m2152a() {
        return this.f631p;
    }

    /* renamed from: b */
    public final String m2150b() {
        return this.f632q;
    }

    /* renamed from: a */
    public static EnumC1041d m2151a(int i) {
        EnumC1041d[] values;
        for (EnumC1041d dVar : values()) {
            if (dVar.m2152a() == i) {
                return dVar;
            }
        }
        return NONE;
    }
}
