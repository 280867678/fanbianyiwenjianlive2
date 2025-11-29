package com.xiaomi.push;

import java.io.IOException;

/* renamed from: com.xiaomi.push.e */
/* loaded from: classes2.dex */
public abstract class AbstractC6439e {
    /* renamed from: a */
    public abstract int mo26326a();

    /* renamed from: a */
    public abstract AbstractC6439e mo2086a(C6330b bVar);

    /* renamed from: a */
    public AbstractC6439e m2083a(byte[] bArr) {
        return m2082a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public AbstractC6439e m2082a(byte[] bArr, int i, int i2) {
        try {
            C6330b a = C6330b.m2599a(bArr, i, i2);
            mo2086a(a);
            a.m2605a(0);
            return this;
        } catch (C6397d e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    /* renamed from: a */
    public abstract void mo2084a(C6361c cVar);

    /* renamed from: a */
    public void m2081a(byte[] bArr, int i, int i2) {
        try {
            C6361c a = C6361c.m2447a(bArr, i, i2);
            mo2084a(a);
            a.m2445b();
        } catch (IOException unused) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m2085a(C6330b bVar, int i) {
        return bVar.m2604a(i);
    }

    /* renamed from: a */
    public byte[] m2087a() {
        byte[] bArr = new byte[mo26328b()];
        m2081a(bArr, 0, bArr.length);
        return bArr;
    }

    /* renamed from: b */
    public abstract int mo26328b();
}
