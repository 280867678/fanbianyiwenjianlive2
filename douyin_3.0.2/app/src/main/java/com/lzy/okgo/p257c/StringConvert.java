package com.lzy.okgo.p257c;

import okhttp3.C6415ad;
import okhttp3.ResponseBody;

/* renamed from: com.lzy.okgo.c.d */
/* loaded from: classes2.dex */
public class StringConvert implements Converter<String> {
    /* renamed from: a */
    public String convertResponse(C6415ad adVar) throws Throwable {
        ResponseBody h = adVar.m1846h();
        if (h == null) {
            return null;
        }
        return h.m1810h();
    }
}
