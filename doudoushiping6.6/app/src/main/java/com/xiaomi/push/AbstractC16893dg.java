package com.xiaomi.push;

import java.io.IOException;

/* renamed from: com.xiaomi.push.dg */
/* loaded from: classes5.dex */
public abstract class AbstractC16893dg {
    /* renamed from: a */
    public abstract void mo20848a(C16842c cVar);

    /* renamed from: a */
    public void m20847a(byte[] bArr, int i, int i2) {
        try {
            C16842c a = C16842c.m21192a(bArr, i, i2);
            mo20848a(a);
            a.m21177c();
        } catch (IOException unused) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m20849a(C16783af afVar, int i) {
        return afVar.m21435b(i);
    }

    /* renamed from: b */
    public AbstractC16893dg m20846b(byte[] bArr) {
        return m20845b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public AbstractC16893dg m20845b(byte[] bArr, int i, int i2) {
        try {
            C16783af a = C16783af.m21437a(bArr, i, i2);
            mo20844c(a);
            a.m21441a(0);
            return this;
        } catch (C16875d e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    /* renamed from: c */
    public abstract AbstractC16893dg mo20844c(C16783af afVar);

    /* renamed from: k */
    public abstract int mo20843k();

    /* renamed from: l */
    public abstract int mo20842l();

    /* renamed from: z */
    public byte[] m20841z() {
        byte[] bArr = new byte[mo20842l()];
        m20847a(bArr, 0, bArr.length);
        return bArr;
    }
}
