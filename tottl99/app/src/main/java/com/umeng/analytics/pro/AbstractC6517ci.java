package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.ci */
/* loaded from: classes.dex */
public abstract class AbstractC6517ci {
    /* renamed from: a */
    public abstract int mo23739a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public void mo23745a(int i) {
    }

    /* renamed from: a */
    public abstract boolean mo23740a();

    /* renamed from: b */
    public abstract void mo23741b();

    /* renamed from: b */
    public void mo23752b(byte[] bArr) {
        mo23742b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public abstract void mo23742b(byte[] bArr, int i, int i2);

    /* renamed from: c */
    public abstract void mo23743c();

    /* renamed from: d */
    public int mo23753d(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int mo23739a = mo23739a(bArr, i + i3, i2 - i3);
            if (mo23739a <= 0) {
                throw new C6518cj("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
            i3 += mo23739a;
        }
        return i3;
    }

    /* renamed from: d */
    public void mo23744d() {
    }

    /* renamed from: f */
    public byte[] mo23749f() {
        return null;
    }

    /* renamed from: g */
    public int mo23750g() {
        return 0;
    }

    /* renamed from: h */
    public int mo23751h() {
        return -1;
    }

    /* renamed from: i */
    public boolean mo23754i() {
        return mo23740a();
    }
}
