package com.alipay.sdk.protocol;

import android.text.TextUtils;
import io.reactivex.annotations.SchedulerSupport;

public enum a {
    None(SchedulerSupport.NONE),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");
    
    private String g;

    private a(String str) {
        this.g = str;
    }

    public static a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        a aVar = None;
        for (a aVar2 : values()) {
            if (str.startsWith(aVar2.g)) {
                aVar = aVar2;
                break;
            }
        }
        return aVar;
    }
}
