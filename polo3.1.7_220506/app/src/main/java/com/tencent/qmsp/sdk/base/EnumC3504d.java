package com.tencent.qmsp.sdk.base;

import android.text.TextUtils;

/* renamed from: com.tencent.qmsp.sdk.base.d */
/* loaded from: classes2.dex */
public enum EnumC3504d {
    UNSUPPORT(-1, "unsupport"),
    HUA_WEI(0, "HUAWEI"),
    XIAOMI(1, "Xiaomi"),
    VIVO(2, "vivo"),
    OPPO(3, "oppo"),
    MOTO(4, "motorola"),
    LENOVO(5, "lenovo"),
    ASUS(6, "asus"),
    SAMSUNG(7, "samsung"),
    MEIZU(8, "meizu"),
    ALPS(9, "alps"),
    NUBIA(10, "nubia"),
    ZTE(11, "ZTE"),
    ONEPLUS(12, "OnePlus"),
    BLACKSHARK(13, "blackshark"),
    FREEMEOS(14, "freemeos"),
    SSUIOS(15, "ssui");
    

    /* renamed from: a */
    public String f10459a;

    EnumC3504d(int i, String str) {
        this.f10459a = str;
    }

    /* renamed from: a */
    public static EnumC3504d m12333a(String str) {
        EnumC3504d[] values;
        if (TextUtils.isEmpty(str)) {
            return UNSUPPORT;
        }
        for (EnumC3504d dVar : values()) {
            if (dVar.f10459a.equalsIgnoreCase(str)) {
                return dVar;
            }
        }
        return UNSUPPORT;
    }
}
