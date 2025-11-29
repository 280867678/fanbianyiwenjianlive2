package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.av */
/* loaded from: classes.dex */
public abstract class TTransport {
    /* renamed from: a */
    public abstract int mo10691a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public void mo10692a(int i) {
    }

    /* renamed from: a */
    public abstract boolean mo10693a();

    /* renamed from: b */
    public abstract void mo10690b();

    /* renamed from: b */
    public void m10689b(byte[] bArr) {
        mo10688b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public abstract void mo10688b(byte[] bArr, int i, int i2);

    /* renamed from: c */
    public abstract void mo10687c();

    /* renamed from: d */
    public int m10685d(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int a = mo10691a(bArr, i + i3, i2 - i3);
            if (a > 0) {
                i3 += a;
            } else {
                throw new TTransportException("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
        }
        return i3;
    }

    /* renamed from: d */
    public void mo10686d() {
    }

    /* renamed from: f */
    public byte[] mo10684f() {
        return null;
    }

    /* renamed from: g */
    public int mo10683g() {
        return 0;
    }

    /* renamed from: h */
    public int mo10682h() {
        return -1;
    }

    /* renamed from: i */
    public boolean m10681i() {
        return mo10693a();
    }
}
