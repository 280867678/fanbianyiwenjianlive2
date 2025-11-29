package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.av */
/* loaded from: classes2.dex */
public abstract class TTransport {
    /* renamed from: a */
    public abstract int mo6887a(byte[] bArr, int i, int i2) throws TTransportException;

    /* renamed from: a */
    public void mo6889a(int i) {
    }

    /* renamed from: a */
    public void m6888a(byte[] bArr) throws TTransportException {
        mo6885b(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public byte[] mo6890a() {
        return null;
    }

    /* renamed from: b */
    public int mo6886b() {
        return 0;
    }

    /* renamed from: b */
    public abstract void mo6885b(byte[] bArr, int i, int i2) throws TTransportException;

    /* renamed from: c */
    public int mo6884c() {
        return -1;
    }

    /* renamed from: c */
    public int m6883c(byte[] bArr, int i, int i2) throws TTransportException {
        int i3 = 0;
        while (i3 < i2) {
            int a = mo6887a(bArr, i + i3, i2 - i3);
            if (a > 0) {
                i3 += a;
            } else {
                throw new TTransportException("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
        }
        return i3;
    }
}
