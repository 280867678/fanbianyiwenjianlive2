package com.google.zxing.common;

import java.util.List;

/* renamed from: com.google.zxing.common.d */
/* loaded from: classes.dex */
public final class DecoderResult {

    /* renamed from: a */
    private final byte[] f23874a;

    /* renamed from: b */
    private int f23875b;

    /* renamed from: c */
    private final String f23876c;

    /* renamed from: d */
    private final List<byte[]> f23877d;

    /* renamed from: e */
    private final String f23878e;

    /* renamed from: f */
    private Integer f23879f;

    /* renamed from: g */
    private Integer f23880g;

    /* renamed from: h */
    private Object f23881h;

    /* renamed from: i */
    private final int f23882i;

    /* renamed from: j */
    private final int f23883j;

    public DecoderResult(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public DecoderResult(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f23874a = bArr;
        this.f23875b = bArr == null ? 0 : bArr.length * 8;
        this.f23876c = str;
        this.f23877d = list;
        this.f23878e = str2;
        this.f23882i = i2;
        this.f23883j = i;
    }

    /* renamed from: a */
    public byte[] m13079a() {
        return this.f23874a;
    }

    /* renamed from: b */
    public int m13075b() {
        return this.f23875b;
    }

    /* renamed from: a */
    public void m13078a(int i) {
        this.f23875b = i;
    }

    /* renamed from: c */
    public String m13073c() {
        return this.f23876c;
    }

    /* renamed from: d */
    public List<byte[]> m13072d() {
        return this.f23877d;
    }

    /* renamed from: e */
    public String m13071e() {
        return this.f23878e;
    }

    /* renamed from: f */
    public Integer m13070f() {
        return this.f23879f;
    }

    /* renamed from: a */
    public void m13077a(Integer num) {
        this.f23879f = num;
    }

    /* renamed from: g */
    public Integer m13069g() {
        return this.f23880g;
    }

    /* renamed from: b */
    public void m13074b(Integer num) {
        this.f23880g = num;
    }

    /* renamed from: h */
    public Object m13068h() {
        return this.f23881h;
    }

    /* renamed from: a */
    public void m13076a(Object obj) {
        this.f23881h = obj;
    }

    /* renamed from: i */
    public boolean m13067i() {
        return this.f23882i >= 0 && this.f23883j >= 0;
    }

    /* renamed from: j */
    public int m13066j() {
        return this.f23882i;
    }

    /* renamed from: k */
    public int m13065k() {
        return this.f23883j;
    }
}
