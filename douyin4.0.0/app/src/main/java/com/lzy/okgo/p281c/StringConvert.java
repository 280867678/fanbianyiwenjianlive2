package com.lzy.okgo.p281c;

import okhttp3.C7483ad;
import okhttp3.ResponseBody;

/* renamed from: com.lzy.okgo.c.d */
/* loaded from: classes2.dex */
public class StringConvert implements Converter<String> {
    /* renamed from: a */
    public String convertResponse(C7483ad adVar) throws Throwable {
        ResponseBody h = adVar.m1846h();
        if (h == null) {
            return null;
        }
        return h.m1810h();
    }
}
