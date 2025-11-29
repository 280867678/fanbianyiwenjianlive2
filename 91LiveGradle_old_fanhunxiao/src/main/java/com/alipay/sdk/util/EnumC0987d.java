package com.alipay.sdk.util;

/* renamed from: com.alipay.sdk.util.d */
public enum EnumC0987d {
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
    NONE(-1, "none");
    

    /* renamed from: p */
    private int f1065p;

    /* renamed from: q */
    private String f1066q;

    private EnumC0987d(int i, String str) {
        this.f1065p = i;
        this.f1066q = str;
    }

    /* renamed from: a */
    public final int mo12735a() {
        return this.f1065p;
    }

    /* renamed from: b */
    public final String mo12736b() {
        return this.f1066q;
    }

    /* renamed from: a */
    public static EnumC0987d m1323a(int i) {
        EnumC0987d[] values = values();
        for (EnumC0987d dVar : values) {
            if (dVar.mo12735a() == i) {
                return dVar;
            }
        }
        return NONE;
    }
}
