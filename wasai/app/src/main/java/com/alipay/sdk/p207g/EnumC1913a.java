package com.alipay.sdk.p207g;

import android.text.TextUtils;

/* renamed from: com.alipay.sdk.g.a */
/* loaded from: classes.dex */
public enum EnumC1913a {
    None("none"),
    WapPay("js://wappay"),
    Update("js://update");
    

    /* renamed from: d */
    private String f8285d;

    EnumC1913a(String str) {
        this.f8285d = str;
    }

    /* renamed from: a */
    public static EnumC1913a m16413a(String str) {
        EnumC1913a[] values;
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC1913a aVar = None;
        for (EnumC1913a aVar2 : values()) {
            if (str.startsWith(aVar2.f8285d)) {
                return aVar2;
            }
        }
        return aVar;
    }
}
