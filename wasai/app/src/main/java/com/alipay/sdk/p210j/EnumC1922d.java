package com.alipay.sdk.p210j;

/* renamed from: com.alipay.sdk.j.d */
/* loaded from: classes.dex */
public enum EnumC1922d {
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
    public String f8320p;

    /* renamed from: q */
    private int f8321q;

    EnumC1922d(int i, String str) {
        this.f8321q = i;
        this.f8320p = str;
    }

    /* renamed from: a */
    public static EnumC1922d m16380a(int i) {
        EnumC1922d[] values;
        for (EnumC1922d dVar : values()) {
            if (dVar.f8321q == i) {
                return dVar;
            }
        }
        return NONE;
    }
}
