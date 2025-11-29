package com.blankj.utilcode.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.C2790g;

/* renamed from: com.blankj.utilcode.util.h */
/* loaded from: classes.dex */
public final class C3383h {

    /* renamed from: a */
    private static final Map<String, C2783f> f13731a = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2783f m14380a() {
        Map<String, C2783f> map = f13731a;
        C2783f c2783f = map.get("logUtilsGson");
        if (c2783f == null) {
            C2783f m16016b = new C2790g().m16013e().m16015c().m16016b();
            map.put("logUtilsGson", m16016b);
            return m16016b;
        }
        return c2783f;
    }
}
