package com.xiaomi.push;

/* renamed from: com.xiaomi.push.jl */
/* loaded from: classes2.dex */
public abstract class AbstractC6610jl {
    /* renamed from: a */
    public int mo26358a() {
        return 0;
    }

    /* renamed from: a */
    public abstract int mo26357a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public void mo943a(int i) {
    }

    /* renamed from: a */
    public abstract void m941a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public byte[] m944a() {
        return null;
    }

    /* renamed from: b */
    public int mo940b() {
        return -1;
    }

    /* renamed from: b */
    public int mo939b(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int a = mo26357a(bArr, i + i3, i2 - i3);
            if (a > 0) {
                i3 += a;
            } else {
                throw new C6611jm("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes.");
            }
        }
        return i3;
    }
}
