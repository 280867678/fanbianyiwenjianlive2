package com.alipay.sdk.protocol;

import android.text.TextUtils;

/* renamed from: com.alipay.sdk.protocol.a */
public enum EnumC0976a {
    None("none"),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");
    

    /* renamed from: g */
    private String f1023g;

    private EnumC0976a(String str) {
        this.f1023g = str;
    }

    /* renamed from: a */
    public static EnumC0976a m1251a(String str) {
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC0976a aVar = None;
        EnumC0976a[] values = values();
        for (EnumC0976a aVar2 : values) {
            if (str.startsWith(aVar2.f1023g)) {
                return aVar2;
            }
        }
        return aVar;
    }
}
