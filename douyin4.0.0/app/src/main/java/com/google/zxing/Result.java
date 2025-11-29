package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* renamed from: com.google.zxing.k */
/* loaded from: classes2.dex */
public final class Result {

    /* renamed from: a */
    private final String f26270a;

    /* renamed from: b */
    private final byte[] f26271b;

    /* renamed from: c */
    private final int f26272c;

    /* renamed from: d */
    private ResultPoint[] f26273d;

    /* renamed from: e */
    private final BarcodeFormat f26274e;

    /* renamed from: f */
    private Map<ResultMetadataType, Object> f26275f;

    /* renamed from: g */
    private final long f26276g;

    public Result(String str, byte[] bArr, ResultPoint[] lVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, lVarArr, barcodeFormat, System.currentTimeMillis());
    }

    public Result(String str, byte[] bArr, ResultPoint[] lVarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, lVarArr, barcodeFormat, j);
    }

    public Result(String str, byte[] bArr, int i, ResultPoint[] lVarArr, BarcodeFormat barcodeFormat, long j) {
        this.f26270a = str;
        this.f26271b = bArr;
        this.f26272c = i;
        this.f26273d = lVarArr;
        this.f26274e = barcodeFormat;
        this.f26275f = null;
        this.f26276g = j;
    }

    /* renamed from: a */
    public String m15263a() {
        return this.f26270a;
    }

    /* renamed from: b */
    public byte[] m15259b() {
        return this.f26271b;
    }

    /* renamed from: c */
    public int m15258c() {
        return this.f26272c;
    }

    /* renamed from: d */
    public ResultPoint[] m15257d() {
        return this.f26273d;
    }

    /* renamed from: e */
    public BarcodeFormat m15256e() {
        return this.f26274e;
    }

    /* renamed from: f */
    public Map<ResultMetadataType, Object> m15255f() {
        return this.f26275f;
    }

    /* renamed from: a */
    public void m15262a(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f26275f == null) {
            this.f26275f = new EnumMap(ResultMetadataType.class);
        }
        this.f26275f.put(resultMetadataType, obj);
    }

    /* renamed from: a */
    public void m15261a(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f26275f;
            if (map2 == null) {
                this.f26275f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: a */
    public void m15260a(ResultPoint[] lVarArr) {
        ResultPoint[] lVarArr2 = this.f26273d;
        if (lVarArr2 == null) {
            this.f26273d = lVarArr;
        } else if (lVarArr != null && lVarArr.length > 0) {
            ResultPoint[] lVarArr3 = new ResultPoint[lVarArr2.length + lVarArr.length];
            System.arraycopy(lVarArr2, 0, lVarArr3, 0, lVarArr2.length);
            System.arraycopy(lVarArr, 0, lVarArr3, lVarArr2.length, lVarArr.length);
            this.f26273d = lVarArr3;
        }
    }

    /* renamed from: g */
    public long m15254g() {
        return this.f26276g;
    }

    public String toString() {
        return this.f26270a;
    }
}
