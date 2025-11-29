package com.google.zxing.common;

import java.util.List;

/* renamed from: com.google.zxing.common.d */
/* loaded from: classes4.dex */
public final class C7063d {

    /* renamed from: a */
    private final byte[] f23228a;

    /* renamed from: b */
    private int f23229b;

    /* renamed from: c */
    private final String f23230c;

    /* renamed from: d */
    private final List<byte[]> f23231d;

    /* renamed from: e */
    private final String f23232e;

    /* renamed from: f */
    private Integer f23233f;

    /* renamed from: g */
    private Integer f23234g;

    /* renamed from: h */
    private Object f23235h;

    /* renamed from: i */
    private final int f23236i;

    /* renamed from: j */
    private final int f23237j;

    public C7063d(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public C7063d(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f23228a = bArr;
        this.f23229b = bArr == null ? 0 : bArr.length * 8;
        this.f23230c = str;
        this.f23231d = list;
        this.f23232e = str2;
        this.f23236i = i2;
        this.f23237j = i;
    }

    /* renamed from: a */
    public byte[] m46768a() {
        return this.f23228a;
    }

    /* renamed from: b */
    public int m46764b() {
        return this.f23229b;
    }

    /* renamed from: a */
    public void m46767a(int i) {
        this.f23229b = i;
    }

    /* renamed from: c */
    public String m46762c() {
        return this.f23230c;
    }

    /* renamed from: d */
    public List<byte[]> m46761d() {
        return this.f23231d;
    }

    /* renamed from: e */
    public String m46760e() {
        return this.f23232e;
    }

    /* renamed from: f */
    public Integer m46759f() {
        return this.f23233f;
    }

    /* renamed from: a */
    public void m46766a(Integer num) {
        this.f23233f = num;
    }

    /* renamed from: g */
    public Integer m46758g() {
        return this.f23234g;
    }

    /* renamed from: b */
    public void m46763b(Integer num) {
        this.f23234g = num;
    }

    /* renamed from: h */
    public Object m46757h() {
        return this.f23235h;
    }

    /* renamed from: a */
    public void m46765a(Object obj) {
        this.f23235h = obj;
    }

    /* renamed from: i */
    public boolean m46756i() {
        return this.f23236i >= 0 && this.f23237j >= 0;
    }

    /* renamed from: j */
    public int m46755j() {
        return this.f23236i;
    }

    /* renamed from: k */
    public int m46754k() {
        return this.f23237j;
    }
}
