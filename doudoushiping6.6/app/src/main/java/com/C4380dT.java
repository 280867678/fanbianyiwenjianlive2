package com;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: ۖۢۢۢۢۖۢۢۖۢۖۢۖۢۖۢۖۖۖۖۢۢۢۢۢۢۢۢۢۢ */
/* renamed from: com.dT */
/* loaded from: classes6.dex */
public final class C4380dT implements AbstractC2608ak {

    /* renamed from: b */
    public final AbstractC2609al f12842b;

    /* renamed from: c */
    public final Inflater f12843c;

    /* renamed from: d */
    public final C4550eD f12844d;

    /* renamed from: a */
    public int f12841a = 0;

    /* renamed from: e */
    public final CRC32 f12845e = new CRC32();

    public C4380dT(AbstractC2608ak akVar) {
        if (akVar != null) {
            this.f12843c = new Inflater(true);
            AbstractC2609al a = C5200ge.m52359a(akVar);
            this.f12842b = a;
            this.f12844d = new C4550eD(a, this.f12843c);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: a */
    public final void m55973a(C13445tf tfVar, long j, long j2) {
        int i;
        C7957jg jgVar = tfVar.f47022a;
        while (true) {
            int i2 = jgVar.f26008c;
            int i3 = jgVar.f26007b;
            if (j >= i2 - i3) {
                j -= i2 - i3;
                jgVar = jgVar.f26011f;
            }
        }
        while (j2 > 0) {
            int min = (int) Math.min(jgVar.f26008c - i, j2);
            this.f12845e.update(jgVar.f26006a, (int) (jgVar.f26007b + j), min);
            j2 -= min;
            jgVar = jgVar.f26011f;
            j = 0;
        }
    }

    /* renamed from: a */
    public final void m55972a(String str, int i, int i2) {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (j == 0) {
            return 0L;
        } else {
            if (this.f12841a == 0) {
                this.f12842b.mo26141b(10L);
                byte e = this.f12842b.mo26155a().m26133e(3L);
                boolean z = ((e >> 1) & 1) == 1;
                if (z) {
                    m55973a(this.f12842b.mo26155a(), 0L, 10L);
                }
                m55972a("ID1ID2", 8075, this.f12842b.readShort());
                this.f12842b.skip(8L);
                if (((e >> 2) & 1) == 1) {
                    this.f12842b.mo26141b(2L);
                    if (z) {
                        m55973a(this.f12842b.mo26155a(), 0L, 2L);
                    }
                    long c = this.f12842b.mo26155a().mo26138c();
                    this.f12842b.mo26141b(c);
                    if (z) {
                        j2 = c;
                        m55973a(this.f12842b.mo26155a(), 0L, c);
                    } else {
                        j2 = c;
                    }
                    this.f12842b.skip(j2);
                }
                if (((e >> 3) & 1) == 1) {
                    long a = this.f12842b.mo26154a((byte) 0);
                    if (a != -1) {
                        if (z) {
                            m55973a(this.f12842b.mo26155a(), 0L, a + 1);
                        }
                        this.f12842b.skip(a + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (((e >> 4) & 1) == 1) {
                    long a2 = this.f12842b.mo26154a((byte) 0);
                    if (a2 != -1) {
                        if (z) {
                            m55973a(this.f12842b.mo26155a(), 0L, a2 + 1);
                        }
                        this.f12842b.skip(a2 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (z) {
                    m55972a("FHCRC", this.f12842b.mo26138c(), (short) this.f12845e.getValue());
                    this.f12845e.reset();
                }
                this.f12841a = 1;
            }
            if (this.f12841a == 1) {
                long j3 = tfVar.f47023b;
                long b = this.f12844d.mo26140b(tfVar, j);
                if (b != -1) {
                    m55973a(tfVar, j3, b);
                    return b;
                }
                this.f12841a = 2;
            }
            if (this.f12841a == 2) {
                m55972a("CRC", this.f12842b.mo26132f(), (int) this.f12845e.getValue());
                m55972a("ISIZE", this.f12842b.mo26132f(), (int) this.f12843c.getBytesWritten());
                this.f12841a = 3;
                if (!this.f12842b.mo26130g()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f12842b.mo26143b();
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12844d.close();
    }
}
