package com.android.volley;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.android.volley.h */
/* loaded from: classes2.dex */
public class C3108h {

    /* renamed from: a */
    public final int f9321a;

    /* renamed from: b */
    public final byte[] f9322b;

    /* renamed from: c */
    public final Map<String, String> f9323c;

    /* renamed from: d */
    public final boolean f9324d;

    /* renamed from: e */
    public final long f9325e;

    public C3108h(int i, byte[] bArr, Map<String, String> map, boolean z, long j) {
        this.f9321a = i;
        this.f9322b = bArr;
        this.f9323c = map;
        this.f9324d = z;
        this.f9325e = j;
    }

    public C3108h(int i, byte[] bArr, Map<String, String> map, boolean z) {
        this(i, bArr, map, z, 0L);
    }

    public C3108h(byte[] bArr) {
        this(200, bArr, Collections.emptyMap(), false, 0L);
    }

    public C3108h(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }
}
