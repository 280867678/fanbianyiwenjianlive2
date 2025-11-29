package com.alipay.sdk.protocol;

import android.text.TextUtils;
import io.reactivex.annotations.SchedulerSupport;

/* renamed from: com.alipay.sdk.protocol.a */
/* loaded from: classes.dex */
public enum EnumC1029a {
    None(SchedulerSupport.NONE),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");
    

    /* renamed from: g */
    private String f560g;

    EnumC1029a(String str) {
        this.f560g = str;
    }

    /* renamed from: a */
    public static EnumC1029a m2112a(String str) {
        EnumC1029a[] values;
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC1029a aVar = None;
        for (EnumC1029a aVar2 : values()) {
            if (str.startsWith(aVar2.f560g)) {
                return aVar2;
            }
        }
        return aVar;
    }
}
