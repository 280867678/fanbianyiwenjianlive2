package com.xiaomi.push;

/* renamed from: com.xiaomi.push.ir */
/* loaded from: classes3.dex */
public abstract class AbstractC17061ir {
    /* renamed from: a */
    public abstract int mo19716a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public void mo19717a(int i) {
    }

    /* renamed from: a */
    public byte[] mo19718a() {
        return null;
    }

    /* renamed from: b */
    public int mo19715b() {
        return 0;
    }

    /* renamed from: b */
    public abstract void mo19714b(byte[] bArr, int i, int i2);

    /* renamed from: c */
    public int mo19713c() {
        return -1;
    }

    /* renamed from: d */
    public int m19712d(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int a = mo19716a(bArr, i + i3, i2 - i3);
            if (a > 0) {
                i3 += a;
            } else {
                throw new C17085jm("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes.");
            }
        }
        return i3;
    }
}
