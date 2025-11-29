package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.ci */
/* loaded from: classes.dex */
public abstract class AbstractC6544ci {
    /* renamed from: a */
    public abstract int mo3711a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public void mo3712a(int i) {
    }

    /* renamed from: a */
    public abstract boolean mo3713a();

    /* renamed from: b */
    public abstract void mo3710b();

    /* renamed from: b */
    public void m3709b(byte[] bArr) {
        mo3708b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public abstract void mo3708b(byte[] bArr, int i, int i2);

    /* renamed from: c */
    public abstract void mo3707c();

    /* renamed from: d */
    public int m3705d(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int mo3711a = mo3711a(bArr, i + i3, i2 - i3);
            if (mo3711a <= 0) {
                throw new C6545cj("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
            i3 += mo3711a;
        }
        return i3;
    }

    /* renamed from: d */
    public void mo3706d() {
    }

    /* renamed from: f */
    public byte[] mo3704f() {
        return null;
    }

    /* renamed from: g */
    public int mo3703g() {
        return 0;
    }

    /* renamed from: h */
    public int mo3702h() {
        return -1;
    }

    /* renamed from: i */
    public boolean m3701i() {
        return mo3713a();
    }
}
