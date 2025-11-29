package com;

/* compiled from: ۢۢۢۖۢۖۖۖۢۖۖۢۢۢۖۖۢۢۖۖۢۖۢۢۖۢۖۢۖۢ */
/* renamed from: com.jg */
/* loaded from: classes6.dex */
public final class C7957jg {

    /* renamed from: a */
    public final byte[] f26006a;

    /* renamed from: b */
    public int f26007b;

    /* renamed from: c */
    public int f26008c;

    /* renamed from: d */
    public boolean f26009d;

    /* renamed from: e */
    public boolean f26010e;

    /* renamed from: f */
    public C7957jg f26011f;

    /* renamed from: g */
    public C7957jg f26012g;

    public C7957jg() {
        this.f26006a = new byte[8192];
        this.f26010e = true;
        this.f26009d = false;
    }

    public C7957jg(C7957jg jgVar) {
        byte[] bArr = jgVar.f26006a;
        int i = jgVar.f26007b;
        int i2 = jgVar.f26008c;
        this.f26006a = bArr;
        this.f26007b = i;
        this.f26008c = i2;
        this.f26010e = false;
        this.f26009d = true;
        jgVar.f26009d = true;
    }

    public C7957jg(byte[] bArr, int i, int i2) {
        this.f26006a = bArr;
        this.f26007b = i;
        this.f26008c = i2;
        this.f26010e = false;
        this.f26009d = true;
    }

    /* renamed from: a */
    public C7957jg m43707a() {
        C7957jg jgVar = this.f26011f;
        if (jgVar == this) {
            jgVar = null;
        }
        C7957jg jgVar2 = this.f26012g;
        jgVar2.f26011f = this.f26011f;
        this.f26011f.f26012g = jgVar2;
        this.f26011f = null;
        this.f26012g = null;
        return jgVar;
    }

    /* renamed from: a */
    public C7957jg m43706a(C7957jg jgVar) {
        jgVar.f26012g = this;
        jgVar.f26011f = this.f26011f;
        this.f26011f.f26012g = jgVar;
        this.f26011f = jgVar;
        return jgVar;
    }

    /* renamed from: a */
    public void m43705a(C7957jg jgVar, int i) {
        if (jgVar.f26010e) {
            int i2 = jgVar.f26008c;
            if (i2 + i > 8192) {
                if (!jgVar.f26009d) {
                    int i3 = jgVar.f26007b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = jgVar.f26006a;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        jgVar.f26008c -= jgVar.f26007b;
                        jgVar.f26007b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f26006a, this.f26007b, jgVar.f26006a, jgVar.f26008c, i);
            jgVar.f26008c += i;
            this.f26007b += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
