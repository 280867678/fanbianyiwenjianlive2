package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.ci */
/* loaded from: classes2.dex */
public abstract class AbstractC6886ci {
    /* renamed from: a */
    public abstract int mo3840a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public void mo3841a(int i) {
    }

    /* renamed from: a */
    public abstract boolean mo3842a();

    /* renamed from: b */
    public abstract void mo3839b();

    /* renamed from: b */
    public void m3838b(byte[] bArr) {
        mo3837b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public abstract void mo3837b(byte[] bArr, int i, int i2);

    /* renamed from: c */
    public abstract void mo3836c();

    /* renamed from: d */
    public int m3834d(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int mo3840a = mo3840a(bArr, i + i3, i2 - i3);
            if (mo3840a <= 0) {
                throw new C6887cj("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
            i3 += mo3840a;
        }
        return i3;
    }

    /* renamed from: d */
    public void mo3835d() {
    }

    /* renamed from: f */
    public byte[] mo3833f() {
        return null;
    }

    /* renamed from: g */
    public int mo3832g() {
        return 0;
    }

    /* renamed from: h */
    public int mo3831h() {
        return -1;
    }

    /* renamed from: i */
    public boolean m3830i() {
        return mo3842a();
    }
}
