package com;

import java.util.logging.Level;

/* compiled from: ۢۖۢۢۢۖۢۢۢۢۢۖۖۢۢۖۢۢۢۢۖۢۖۢۢۖۢۢۢۢ */
/* renamed from: com.bd */
/* loaded from: classes6.dex */
public final class C3489bd implements AbstractC2608ak {

    /* renamed from: a */
    public final AbstractC2609al f10396a;

    /* renamed from: b */
    public int f10397b;

    /* renamed from: c */
    public byte f10398c;

    /* renamed from: d */
    public int f10399d;

    /* renamed from: e */
    public int f10400e;

    /* renamed from: f */
    public short f10401f;

    public C3489bd(AbstractC2609al alVar) {
        this.f10396a = alVar;
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        int i;
        int readInt;
        do {
            int i2 = this.f10400e;
            if (i2 == 0) {
                this.f10396a.skip(this.f10401f);
                this.f10401f = (short) 0;
                if ((this.f10398c & 4) != 0) {
                    return -1L;
                }
                i = this.f10399d;
                int a = C3491bf.m60323a(this.f10396a);
                this.f10400e = a;
                this.f10397b = a;
                byte readByte = (byte) (this.f10396a.readByte() & 255);
                this.f10398c = (byte) (this.f10396a.readByte() & 255);
                if (C3491bf.f10402e.isLoggable(Level.FINE)) {
                    C3491bf.f10402e.fine(C8588oV.m42091a(true, this.f10399d, this.f10397b, readByte, this.f10398c));
                }
                readInt = this.f10396a.readInt() & Integer.MAX_VALUE;
                this.f10399d = readInt;
                if (readByte != 9) {
                    C8588oV.m42090b("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
                    throw null;
                }
            } else {
                long b = this.f10396a.mo26140b(tfVar, Math.min(j, i2));
                if (b == -1) {
                    return -1L;
                }
                this.f10400e = (int) (this.f10400e - b);
                return b;
            }
        } while (readInt == i);
        C8588oV.m42090b("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f10396a.mo26143b();
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
