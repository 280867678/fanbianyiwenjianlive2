package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* renamed from: com.google.zxing.k */
/* loaded from: classes.dex */
public final class Result {

    /* renamed from: a */
    private final String f24244a;

    /* renamed from: b */
    private final byte[] f24245b;

    /* renamed from: c */
    private final int f24246c;

    /* renamed from: d */
    private ResultPoint[] f24247d;

    /* renamed from: e */
    private final BarcodeFormat f24248e;

    /* renamed from: f */
    private Map<ResultMetadataType, Object> f24249f;

    /* renamed from: g */
    private final long f24250g;

    public Result(String str, byte[] bArr, ResultPoint[] lVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, lVarArr, barcodeFormat, System.currentTimeMillis());
    }

    public Result(String str, byte[] bArr, ResultPoint[] lVarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, lVarArr, barcodeFormat, j);
    }

    public Result(String str, byte[] bArr, int i, ResultPoint[] lVarArr, BarcodeFormat barcodeFormat, long j) {
        this.f24244a = str;
        this.f24245b = bArr;
        this.f24246c = i;
        this.f24247d = lVarArr;
        this.f24248e = barcodeFormat;
        this.f24249f = null;
        this.f24250g = j;
    }

    /* renamed from: a */
    public String m12678a() {
        return this.f24244a;
    }

    /* renamed from: b */
    public byte[] m12674b() {
        return this.f24245b;
    }

    /* renamed from: c */
    public int m12673c() {
        return this.f24246c;
    }

    /* renamed from: d */
    public ResultPoint[] m12672d() {
        return this.f24247d;
    }

    /* renamed from: e */
    public BarcodeFormat m12671e() {
        return this.f24248e;
    }

    /* renamed from: f */
    public Map<ResultMetadataType, Object> m12670f() {
        return this.f24249f;
    }

    /* renamed from: a */
    public void m12677a(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f24249f == null) {
            this.f24249f = new EnumMap(ResultMetadataType.class);
        }
        this.f24249f.put(resultMetadataType, obj);
    }

    /* renamed from: a */
    public void m12676a(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f24249f;
            if (map2 == null) {
                this.f24249f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: a */
    public void m12675a(ResultPoint[] lVarArr) {
        ResultPoint[] lVarArr2 = this.f24247d;
        if (lVarArr2 == null) {
            this.f24247d = lVarArr;
        } else if (lVarArr != null && lVarArr.length > 0) {
            ResultPoint[] lVarArr3 = new ResultPoint[lVarArr2.length + lVarArr.length];
            System.arraycopy(lVarArr2, 0, lVarArr3, 0, lVarArr2.length);
            System.arraycopy(lVarArr, 0, lVarArr3, lVarArr2.length, lVarArr.length);
            this.f24247d = lVarArr3;
        }
    }

    /* renamed from: g */
    public long m12669g() {
        return this.f24250g;
    }

    public String toString() {
        return this.f24244a;
    }
}
