package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* compiled from: Result.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final String f7416a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f7417b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7418c;

    /* renamed from: d  reason: collision with root package name */
    private l[] f7419d;
    private final BarcodeFormat e;
    private Map<ResultMetadataType, Object> f;
    private final long g;

    public k(String str, byte[] bArr, l[] lVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, lVarArr, barcodeFormat, System.currentTimeMillis());
    }

    public BarcodeFormat a() {
        return this.e;
    }

    public int b() {
        return this.f7418c;
    }

    public byte[] c() {
        return this.f7417b;
    }

    public Map<ResultMetadataType, Object> d() {
        return this.f;
    }

    public l[] e() {
        return this.f7419d;
    }

    public String f() {
        return this.f7416a;
    }

    public long g() {
        return this.g;
    }

    public String toString() {
        return this.f7416a;
    }

    public k(String str, byte[] bArr, l[] lVarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, lVarArr, barcodeFormat, j);
    }

    public void a(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f == null) {
            this.f = new EnumMap(ResultMetadataType.class);
        }
        this.f.put(resultMetadataType, obj);
    }

    public k(String str, byte[] bArr, int i, l[] lVarArr, BarcodeFormat barcodeFormat, long j) {
        this.f7416a = str;
        this.f7417b = bArr;
        this.f7418c = i;
        this.f7419d = lVarArr;
        this.e = barcodeFormat;
        this.f = null;
        this.g = j;
    }

    public void a(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f;
            if (map2 == null) {
                this.f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void a(l[] lVarArr) {
        l[] lVarArr2 = this.f7419d;
        if (lVarArr2 == null) {
            this.f7419d = lVarArr;
        } else if (lVarArr != null && lVarArr.length > 0) {
            l[] lVarArr3 = new l[lVarArr2.length + lVarArr.length];
            System.arraycopy(lVarArr2, 0, lVarArr3, 0, lVarArr2.length);
            System.arraycopy(lVarArr, 0, lVarArr3, lVarArr2.length, lVarArr.length);
            this.f7419d = lVarArr3;
        }
    }
}
