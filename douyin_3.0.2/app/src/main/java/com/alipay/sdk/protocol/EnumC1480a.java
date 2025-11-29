package com.alipay.sdk.protocol;

import android.text.TextUtils;

/* renamed from: com.alipay.sdk.protocol.a */
/* loaded from: classes.dex */
public enum EnumC1480a {
    None("none"),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");
    

    /* renamed from: g */
    private String f9962g;

    EnumC1480a(String str) {
        this.f9962g = str;
    }

    /* renamed from: a */
    public static EnumC1480a m28717a(String str) {
        EnumC1480a[] values;
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC1480a aVar = None;
        for (EnumC1480a aVar2 : values()) {
            if (str.startsWith(aVar2.f9962g)) {
                return aVar2;
            }
        }
        return aVar;
    }
}
