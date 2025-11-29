package com.tencent.beacon.p023a.p024a;

import java.util.Map;

/* renamed from: com.tencent.beacon.a.a.c */
/* loaded from: classes2.dex */
public final class BusEvent {

    /* renamed from: a */
    public int f9803a;

    /* renamed from: b */
    public Map<String, Object> f9804b;

    public BusEvent(int i, Map<String, Object> map) {
        this.f9803a = i;
        this.f9804b = map;
    }

    public String toString() {
        return "BusEvent{channel=" + this.f9803a + ", params=" + this.f9804b + '}';
    }

    public BusEvent(int i) {
        this.f9803a = i;
    }
}
