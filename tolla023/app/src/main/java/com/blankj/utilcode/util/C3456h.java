package com.blankj.utilcode.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.C2814g;

/* renamed from: com.blankj.utilcode.util.h */
/* loaded from: classes.dex */
public final class C3456h {

    /* renamed from: a */
    private static final Map<String, C2807f> f13904a = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2807f m15291a() {
        Map<String, C2807f> map = f13904a;
        C2807f c2807f = map.get("logUtilsGson");
        if (c2807f == null) {
            C2807f m17023b = new C2814g().m17020e().m17022c().m17023b();
            map.put("logUtilsGson", m17023b);
            return m17023b;
        }
        return c2807f;
    }
}
