package com.blankj.utilcode.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.C2772g;

/* renamed from: com.blankj.utilcode.util.h */
/* loaded from: classes.dex */
public final class C3365h {

    /* renamed from: a */
    private static final Map<String, C2765f> f13725a = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2765f m15444a() {
        Map<String, C2765f> map = f13725a;
        C2765f c2765f = map.get("logUtilsGson");
        if (c2765f == null) {
            C2765f mo9894b = new C2772g().mo9897e().mo9895c().mo9894b();
            map.put("logUtilsGson", mo9894b);
            return mo9894b;
        }
        return c2765f;
    }
}
