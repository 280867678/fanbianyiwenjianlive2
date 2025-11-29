package com.one.cucumber.utils;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.one.cucumber.utils.aw */
/* loaded from: classes3.dex */
public class C10646aw {

    /* renamed from: a */
    private static Map<String, Long> f36169a = new HashMap();

    /* renamed from: a */
    public static void m36481a(String str) {
        Long put = f36169a.put(str, Long.valueOf(System.currentTimeMillis()));
        if (put != null) {
            C10624ag.m36660a("TimeLogUtil", "addRemark remark time:" + (System.currentTimeMillis() - put.longValue()));
            f36169a.remove(str);
        }
    }
}
