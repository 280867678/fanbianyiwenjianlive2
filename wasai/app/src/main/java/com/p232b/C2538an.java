package com.p232b;

import java.util.Map;

/* compiled from: ADIURequest.java */
/* renamed from: com.b.an */
/* loaded from: classes.dex */
public final class C2538an extends AbstractC2547as {

    /* renamed from: a */
    private byte[] f12487a;

    /* renamed from: b */
    private Map<String, String> f12488b;

    public C2538an(byte[] bArr, Map<String, String> map) {
        this.f12487a = bArr;
        this.f12488b = map;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: a */
    public final Map<String, String> mo11581a() {
        return null;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: b */
    public final Map<String, String> mo11580b() {
        return this.f12488b;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: c */
    public final String mo11579c() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: d */
    public final byte[] mo11683d() {
        return this.f12487a;
    }
}
