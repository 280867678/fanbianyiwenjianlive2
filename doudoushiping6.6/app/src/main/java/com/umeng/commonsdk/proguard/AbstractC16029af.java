package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.af */
/* loaded from: classes3.dex */
public abstract class AbstractC16029af {
    /* renamed from: a */
    public abstract int mo24206a(byte[] bArr, int i, int i2) throws C16055az;

    /* renamed from: a */
    public void mo24208a(int i) {
    }

    /* renamed from: a */
    public abstract boolean mo24209a();

    /* renamed from: b */
    public abstract void mo24205b() throws C16055az;

    /* renamed from: b */
    public abstract void mo24204b(byte[] bArr, int i, int i2) throws C16055az;

    /* renamed from: c */
    public abstract void mo24203c();

    /* renamed from: d */
    public void mo24210d() throws C16055az {
    }

    /* renamed from: f */
    public byte[] mo24200f() {
        return null;
    }

    /* renamed from: g */
    public int mo24199g() {
        return 0;
    }

    /* renamed from: h */
    public int mo24198h() {
        return -1;
    }

    /* renamed from: i */
    public boolean m24423i() {
        return mo24209a();
    }

    /* renamed from: d */
    public int m24424d(byte[] bArr, int i, int i2) throws C16055az {
        int i3 = 0;
        while (i3 < i2) {
            int a = mo24206a(bArr, i + i3, i2 - i3);
            if (a > 0) {
                i3 += a;
            } else {
                throw new C16055az("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
        }
        return i3;
    }

    /* renamed from: b */
    public void m24425b(byte[] bArr) throws C16055az {
        mo24204b(bArr, 0, bArr.length);
    }
}
