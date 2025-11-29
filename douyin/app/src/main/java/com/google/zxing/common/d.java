package com.google.zxing.common;

import java.util.List;

/* compiled from: DecoderResult.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7353a;

    /* renamed from: b  reason: collision with root package name */
    private int f7354b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7355c;

    /* renamed from: d  reason: collision with root package name */
    private final List<byte[]> f7356d;
    private final String e;
    private Integer f;
    private Integer g;
    private Object h;
    private final int i;
    private final int j;

    public d(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public void a(int i) {
        this.f7354b = i;
    }

    public String b() {
        return this.e;
    }

    public Integer c() {
        return this.g;
    }

    public Integer d() {
        return this.f;
    }

    public int e() {
        return this.f7354b;
    }

    public Object f() {
        return this.h;
    }

    public byte[] g() {
        return this.f7353a;
    }

    public int h() {
        return this.i;
    }

    public int i() {
        return this.j;
    }

    public String j() {
        return this.f7355c;
    }

    public boolean k() {
        return this.i >= 0 && this.j >= 0;
    }

    public d(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f7353a = bArr;
        this.f7354b = bArr == null ? 0 : bArr.length * 8;
        this.f7355c = str;
        this.f7356d = list;
        this.e = str2;
        this.i = i2;
        this.j = i;
    }

    public List<byte[]> a() {
        return this.f7356d;
    }

    public void b(Integer num) {
        this.f = num;
    }

    public void a(Integer num) {
        this.g = num;
    }

    public void a(Object obj) {
        this.h = obj;
    }
}
