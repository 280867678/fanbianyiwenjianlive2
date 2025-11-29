package tencent.p704vt;

import java.io.EOFException;
import java.io.IOException;
import java.util.logging.Logger;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import tencent.p583s1.outline;

/* renamed from: tencent.vt.m */
/* loaded from: classes.dex */
public final class GzipSource implements AbstractC5977y {

    /* renamed from: b */
    public final BufferedSource f22800b;

    /* renamed from: c */
    public final Inflater f22801c;

    /* renamed from: d */
    public final InflaterSource f22802d;

    /* renamed from: a */
    public int f22799a = 0;

    /* renamed from: e */
    public final CRC32 f22803e = new CRC32();

    public GzipSource(AbstractC5977y yVar) {
        if (yVar != null) {
            Inflater inflater = new Inflater(true);
            this.f22801c = inflater;
            Logger logger = Okio.f22808a;
            RealBufferedSource tVar = new RealBufferedSource(yVar);
            this.f22800b = tVar;
            this.f22802d = new InflaterSource(tVar, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: L */
    public long mo2041L(C5969f fVar, long j) {
        long j2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException(outline.m3665A("byteCount < 0: ", j));
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.f22799a == 0) {
                this.f22800b.mo2078Z(10L);
                byte k0 = this.f22800b.mo2075c().m2128k0(3L);
                boolean z = ((k0 >> 1) & 1) == 1;
                if (z) {
                    m2103q(this.f22800b.mo2075c(), 0L, 10L);
                }
                m2104b("ID1ID2", 8075, this.f22800b.readShort());
                this.f22800b.mo2077a(8L);
                if (((k0 >> 2) & 1) == 1) {
                    this.f22800b.mo2078Z(2L);
                    if (z) {
                        m2103q(this.f22800b.mo2075c(), 0L, 2L);
                    }
                    long H = this.f22800b.mo2075c().mo2082H();
                    this.f22800b.mo2078Z(H);
                    if (z) {
                        j2 = H;
                        m2103q(this.f22800b.mo2075c(), 0L, H);
                    } else {
                        j2 = H;
                    }
                    this.f22800b.mo2077a(j2);
                }
                if (((k0 >> 3) & 1) == 1) {
                    long f0 = this.f22800b.mo2073f0((byte) 0);
                    if (f0 != -1) {
                        if (z) {
                            m2103q(this.f22800b.mo2075c(), 0L, f0 + 1);
                        }
                        this.f22800b.mo2077a(f0 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (((k0 >> 4) & 1) == 1) {
                    long f02 = this.f22800b.mo2073f0((byte) 0);
                    if (f02 != -1) {
                        if (z) {
                            m2103q(this.f22800b.mo2075c(), 0L, f02 + 1);
                        }
                        this.f22800b.mo2077a(f02 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (z) {
                    m2104b("FHCRC", this.f22800b.mo2082H(), (short) this.f22803e.getValue());
                    this.f22803e.reset();
                }
                this.f22799a = 1;
            }
            if (this.f22799a == 1) {
                long j3 = fVar.f22791b;
                long L = this.f22802d.mo2041L(fVar, j);
                if (L != -1) {
                    m2103q(fVar, j3, L);
                    return L;
                }
                this.f22799a = 2;
            }
            if (this.f22799a == 2) {
                m2104b("CRC", this.f22800b.mo2064x(), (int) this.f22803e.getValue());
                m2104b("ISIZE", this.f22800b.mo2064x(), (int) this.f22801c.getBytesWritten());
                this.f22799a = 3;
                if (!this.f22800b.mo2084A()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    /* renamed from: b */
    public final void m2104b(String str, int i, int i2) {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f22802d.close();
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: d */
    public Timeout mo2040d() {
        return this.f22800b.mo2040d();
    }

    /* renamed from: q */
    public final void m2103q(C5969f fVar, long j, long j2) {
        int i;
        Segment uVar = fVar.f22790a;
        while (true) {
            int i2 = uVar.f22825c;
            int i3 = uVar.f22824b;
            if (j >= i2 - i3) {
                j -= i2 - i3;
                uVar = uVar.f22828f;
            }
        }
        while (j2 > 0) {
            int min = (int) Math.min(uVar.f22825c - i, j2);
            this.f22803e.update(uVar.f22823a, (int) (uVar.f22824b + j), min);
            j2 -= min;
            uVar = uVar.f22828f;
            j = 0;
        }
    }
}
