package com.amap.api.p215b.p216a;

import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LogUpdateRequest.java */
/* renamed from: com.amap.api.b.a.ad */
/* loaded from: classes.dex */
public class C2225ad extends AbstractC2290bm {

    /* renamed from: a */
    private byte[] f10968a;

    /* renamed from: b */
    private String f10969b;

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d */
    public Map<String, String> mo13249d() {
        return null;
    }

    public C2225ad(byte[] bArr, String str) {
        this.f10969b = "1";
        this.f10968a = (byte[]) bArr.clone();
        this.f10969b = str;
    }

    /* renamed from: a */
    private String m13677a() {
        byte[] a = C2369s.m13085a(C2376z.f11442b);
        byte[] bArr = new byte[a.length + 50];
        System.arraycopy(this.f10968a, 0, bArr, 0, 50);
        System.arraycopy(a, 0, bArr, 50, a.length);
        return C2364p.m13132a(bArr);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: e */
    public Map<String, String> mo13212e() {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpConstants.Header.CONTENT_TYPE, "application/zip");
        hashMap.put(HttpConstants.Header.CONTENT_LENGTH, String.valueOf(this.f10968a.length));
        return hashMap;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d_ */
    public String mo13213d_() {
        return String.format(C2369s.m13075c(C2376z.f11443c), "1", this.f10969b, "1", "open", m13677a());
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: h */
    public byte[] mo13245h() {
        return this.f10968a;
    }
}
