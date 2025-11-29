package com.alipay.sdk.protocol;

import android.text.TextUtils;

/* renamed from: com.alipay.sdk.protocol.a */
/* loaded from: classes.dex */
public enum EnumC2603a {
    None("none"),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");
    

    /* renamed from: h */
    public String f8910h;

    EnumC2603a(String str) {
        this.f8910h = str;
    }

    /* renamed from: a */
    public static EnumC2603a m35529a(String str) {
        EnumC2603a[] values;
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC2603a aVar = None;
        for (EnumC2603a aVar2 : values()) {
            if (str.startsWith(aVar2.f8910h)) {
                return aVar2;
            }
        }
        return aVar;
    }
}
