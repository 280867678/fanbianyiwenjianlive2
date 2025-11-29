package com.tencent.beacon.a.a;

import java.util.Map;

/* compiled from: BusEvent.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public int f5902a;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, Object> f5903b;

    public c(int i2, Map<String, Object> map) {
        this.f5902a = i2;
        this.f5903b = map;
    }

    public String toString() {
        return "BusEvent{channel=" + this.f5902a + ", params=" + this.f5903b + '}';
    }

    public c(int i2) {
        this.f5902a = i2;
    }
}
