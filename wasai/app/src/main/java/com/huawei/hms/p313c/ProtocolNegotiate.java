package com.huawei.hms.p313c;

import java.util.List;

/* renamed from: com.huawei.hms.c.k */
/* loaded from: classes.dex */
public class ProtocolNegotiate {

    /* renamed from: a */
    private static ProtocolNegotiate f15455a = new ProtocolNegotiate();

    /* renamed from: b */
    private int f15456b = 1;

    /* renamed from: a */
    public static ProtocolNegotiate m9206a() {
        return f15455a;
    }

    /* renamed from: a */
    public int m9205a(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            this.f15456b = 1;
            return this.f15456b;
        }
        if (!list.contains(2)) {
            this.f15456b = list.get(list.size() - 1).intValue();
        } else {
            this.f15456b = 2;
        }
        return this.f15456b;
    }

    /* renamed from: b */
    public int m9204b() {
        return this.f15456b;
    }
}
