package com.google.zxing.common;

import java.util.List;

/* renamed from: com.google.zxing.common.d */
/* loaded from: classes2.dex */
public final class DecoderResult {

    /* renamed from: a */
    private final byte[] f25900a;

    /* renamed from: b */
    private int f25901b;

    /* renamed from: c */
    private final String f25902c;

    /* renamed from: d */
    private final List<byte[]> f25903d;

    /* renamed from: e */
    private final String f25904e;

    /* renamed from: f */
    private Integer f25905f;

    /* renamed from: g */
    private Integer f25906g;

    /* renamed from: h */
    private Object f25907h;

    /* renamed from: i */
    private final int f25908i;

    /* renamed from: j */
    private final int f25909j;

    public DecoderResult(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public DecoderResult(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f25900a = bArr;
        this.f25901b = bArr == null ? 0 : bArr.length * 8;
        this.f25902c = str;
        this.f25903d = list;
        this.f25904e = str2;
        this.f25908i = i2;
        this.f25909j = i;
    }

    /* renamed from: a */
    public byte[] m15664a() {
        return this.f25900a;
    }

    /* renamed from: b */
    public int m15660b() {
        return this.f25901b;
    }

    /* renamed from: a */
    public void m15663a(int i) {
        this.f25901b = i;
    }

    /* renamed from: c */
    public String m15658c() {
        return this.f25902c;
    }

    /* renamed from: d */
    public List<byte[]> m15657d() {
        return this.f25903d;
    }

    /* renamed from: e */
    public String m15656e() {
        return this.f25904e;
    }

    /* renamed from: f */
    public Integer m15655f() {
        return this.f25905f;
    }

    /* renamed from: a */
    public void m15662a(Integer num) {
        this.f25905f = num;
    }

    /* renamed from: g */
    public Integer m15654g() {
        return this.f25906g;
    }

    /* renamed from: b */
    public void m15659b(Integer num) {
        this.f25906g = num;
    }

    /* renamed from: h */
    public Object m15653h() {
        return this.f25907h;
    }

    /* renamed from: a */
    public void m15661a(Object obj) {
        this.f25907h = obj;
    }

    /* renamed from: i */
    public boolean m15652i() {
        return this.f25908i >= 0 && this.f25909j >= 0;
    }

    /* renamed from: j */
    public int m15651j() {
        return this.f25908i;
    }

    /* renamed from: k */
    public int m15650k() {
        return this.f25909j;
    }
}
