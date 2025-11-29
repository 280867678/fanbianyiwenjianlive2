package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* renamed from: com.google.zxing.k */
/* loaded from: classes4.dex */
public final class C7107k {

    /* renamed from: a */
    private final String f23385a;

    /* renamed from: b */
    private final byte[] f23386b;

    /* renamed from: c */
    private final int f23387c;

    /* renamed from: d */
    private C7108l[] f23388d;

    /* renamed from: e */
    private final BarcodeFormat f23389e;

    /* renamed from: f */
    private Map<ResultMetadataType, Object> f23390f;

    /* renamed from: g */
    private final long f23391g;

    public C7107k(String str, byte[] bArr, C7108l[] lVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, lVarArr, barcodeFormat, System.currentTimeMillis());
    }

    public C7107k(String str, byte[] bArr, C7108l[] lVarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, lVarArr, barcodeFormat, j);
    }

    public C7107k(String str, byte[] bArr, int i, C7108l[] lVarArr, BarcodeFormat barcodeFormat, long j) {
        this.f23385a = str;
        this.f23386b = bArr;
        this.f23387c = i;
        this.f23388d = lVarArr;
        this.f23389e = barcodeFormat;
        this.f23390f = null;
        this.f23391g = j;
    }

    /* renamed from: a */
    public String m46555a() {
        return this.f23385a;
    }

    /* renamed from: b */
    public byte[] m46551b() {
        return this.f23386b;
    }

    /* renamed from: c */
    public int m46550c() {
        return this.f23387c;
    }

    /* renamed from: d */
    public C7108l[] m46549d() {
        return this.f23388d;
    }

    /* renamed from: e */
    public BarcodeFormat m46548e() {
        return this.f23389e;
    }

    /* renamed from: f */
    public Map<ResultMetadataType, Object> m46547f() {
        return this.f23390f;
    }

    /* renamed from: a */
    public void m46554a(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f23390f == null) {
            this.f23390f = new EnumMap(ResultMetadataType.class);
        }
        this.f23390f.put(resultMetadataType, obj);
    }

    /* renamed from: a */
    public void m46553a(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f23390f;
            if (map2 == null) {
                this.f23390f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: a */
    public void m46552a(C7108l[] lVarArr) {
        C7108l[] lVarArr2 = this.f23388d;
        if (lVarArr2 == null) {
            this.f23388d = lVarArr;
        } else if (lVarArr != null && lVarArr.length > 0) {
            C7108l[] lVarArr3 = new C7108l[lVarArr2.length + lVarArr.length];
            System.arraycopy(lVarArr2, 0, lVarArr3, 0, lVarArr2.length);
            System.arraycopy(lVarArr, 0, lVarArr3, lVarArr2.length, lVarArr.length);
            this.f23388d = lVarArr3;
        }
    }

    /* renamed from: g */
    public long m46546g() {
        return this.f23391g;
    }

    public String toString() {
        return this.f23385a;
    }
}
