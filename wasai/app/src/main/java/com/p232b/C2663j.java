package com.p232b;

import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LogUpdateRequest.java */
/* renamed from: com.b.j */
/* loaded from: classes.dex */
public final class C2663j extends AbstractC2547as {

    /* renamed from: a */
    private byte[] f13283a;

    /* renamed from: b */
    private String f13284b;

    public C2663j(byte[] bArr, String str) {
        this.f13284b = "1";
        this.f13283a = (byte[]) bArr.clone();
        this.f13284b = str;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: a */
    public final Map<String, String> mo11581a() {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpConstants.Header.CONTENT_TYPE, "application/zip");
        hashMap.put(HttpConstants.Header.CONTENT_LENGTH, String.valueOf(this.f13283a.length));
        return hashMap;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: b */
    public final Map<String, String> mo11580b() {
        return null;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: c */
    public final String mo11579c() {
        String c = C2653do.m11714c(C2658f.f13264c);
        byte[] a = C2653do.m11724a(C2658f.f13263b);
        byte[] bArr = new byte[a.length + 50];
        System.arraycopy(this.f13283a, 0, bArr, 0, 50);
        System.arraycopy(a, 0, bArr, 50, a.length);
        return String.format(c, "1", this.f13284b, "1", "open", C2647dk.m11770a(bArr));
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: d */
    public final byte[] mo11683d() {
        return this.f13283a;
    }
}
