package com.efs.sdk.net.p313b;

import java.util.Map;

/* renamed from: com.efs.sdk.net.b.a */
/* loaded from: classes.dex */
public final class C4160a {
    /* renamed from: a */
    public static long m17998a(Map<String, Long> map, String str, String str2) {
        if (!map.containsKey(str) || !map.containsKey(str2)) {
            return 0L;
        }
        return map.get(str2).longValue() - map.get(str).longValue();
    }
}
