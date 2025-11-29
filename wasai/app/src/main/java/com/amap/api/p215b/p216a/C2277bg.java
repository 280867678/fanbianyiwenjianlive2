package com.amap.api.p215b.p216a;

import java.util.Map;

/* compiled from: ADIURequest.java */
/* renamed from: com.amap.api.b.a.bg */
/* loaded from: classes.dex */
public class C2277bg extends AbstractC2290bm {

    /* renamed from: a */
    private byte[] f11136a;

    /* renamed from: b */
    private Map<String, String> f11137b;

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d_ */
    public String mo13213d_() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: e */
    public Map<String, String> mo13212e() {
        return null;
    }

    public C2277bg(byte[] bArr, Map<String, String> map) {
        this.f11136a = bArr;
        this.f11137b = map;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d */
    public Map<String, String> mo13249d() {
        return this.f11137b;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: h */
    public byte[] mo13245h() {
        return this.f11136a;
    }
}
