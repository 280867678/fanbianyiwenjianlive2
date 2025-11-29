package com.alipay.sdk.protocol;

import android.text.TextUtils;
import io.reactivex.annotations.AbstractC17760g;

/* renamed from: com.alipay.sdk.protocol.a */
/* loaded from: classes2.dex */
public enum EnumC2781a {
    None(AbstractC17760g.f56392a),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");
    

    /* renamed from: g */
    private String f5719g;

    EnumC2781a(String str) {
        this.f5719g = str;
    }

    /* renamed from: a */
    public static EnumC2781a m66605a(String str) {
        EnumC2781a[] values;
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC2781a aVar = None;
        for (EnumC2781a aVar2 : values()) {
            if (str.startsWith(aVar2.f5719g)) {
                return aVar2;
            }
        }
        return aVar;
    }
}
