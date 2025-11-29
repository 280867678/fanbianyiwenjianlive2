package com.efs.sdk.net.p312b;

import java.util.Map;

/* renamed from: com.efs.sdk.net.b.a */
/* loaded from: classes.dex */
public final class C4182a {
    /* renamed from: a */
    public static long m12448a(Map<String, Long> map, String str, String str2) {
        if (!map.containsKey(str) || !map.containsKey(str2)) {
            return 0L;
        }
        return map.get(str2).longValue() - map.get(str).longValue();
    }
}
