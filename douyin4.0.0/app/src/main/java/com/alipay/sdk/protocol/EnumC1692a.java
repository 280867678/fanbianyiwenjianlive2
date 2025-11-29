package com.alipay.sdk.protocol;

import android.text.TextUtils;

/* renamed from: com.alipay.sdk.protocol.a */
/* loaded from: classes.dex */
public enum EnumC1692a {
    None("none"),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");
    

    /* renamed from: g */
    private String f11492g;

    EnumC1692a(String str) {
        this.f11492g = str;
    }

    /* renamed from: a */
    public static EnumC1692a m32561a(String str) {
        EnumC1692a[] values;
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC1692a aVar = None;
        for (EnumC1692a aVar2 : values()) {
            if (str.startsWith(aVar2.f11492g)) {
                return aVar2;
            }
        }
        return aVar;
    }
}
