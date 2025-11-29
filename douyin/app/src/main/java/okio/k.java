package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: GzipSource.java */
/* loaded from: classes2.dex */
public final class k implements x {
    private static final byte A0 = 3;
    private static final byte t0 = 1;
    private static final byte u0 = 2;
    private static final byte v0 = 3;
    private static final byte w0 = 4;
    private static final byte x0 = 0;
    private static final byte y0 = 1;
    private static final byte z0 = 2;
    private final e p0;
    private final Inflater q0;
    private final n r0;
    private int o0 = 0;
    private final CRC32 s0 = new CRC32();

    public k(x xVar) {
        if (xVar != null) {
            this.q0 = new Inflater(true);
            this.p0 = o.a(xVar);
            this.r0 = new n(this.p0, this.q0);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    private void b() throws IOException {
        this.p0.i(10L);
        byte j = this.p0.c().j(3L);
        boolean z = ((j >> 1) & 1) == 1;
        if (z) {
            a(this.p0.c(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.p0.readShort());
        this.p0.skip(8L);
        if (((j >> 2) & 1) == 1) {
            this.p0.i(2L);
            if (z) {
                a(this.p0.c(), 0L, 2L);
            }
            long p = this.p0.c().p();
            this.p0.i(p);
            if (z) {
                a(this.p0.c(), 0L, p);
            }
            this.p0.skip(p);
        }
        if (((j >> 3) & 1) == 1) {
            long a2 = this.p0.a((byte) 0);
            if (a2 != -1) {
                if (z) {
                    a(this.p0.c(), 0L, a2 + 1);
                }
                this.p0.skip(a2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((j >> 4) & 1) == 1) {
            long a3 = this.p0.a((byte) 0);
            if (a3 != -1) {
                if (z) {
                    a(this.p0.c(), 0L, a3 + 1);
                }
                this.p0.skip(a3 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            a("FHCRC", this.p0.p(), (short) this.s0.getValue());
            this.s0.reset();
        }
    }

    private void d() throws IOException {
        a("CRC", this.p0.n(), (int) this.s0.getValue());
        a("ISIZE", this.p0.n(), (int) this.q0.getBytesWritten());
    }

    @Override // okio.x
    public y a() {
        return this.p0.a();
    }

    @Override // okio.x
    public long c(c cVar, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.o0 == 0) {
                b();
                this.o0 = 1;
            }
            if (this.o0 == 1) {
                long j2 = cVar.p0;
                long c2 = this.r0.c(cVar, j);
                if (c2 != -1) {
                    a(cVar, j2, c2);
                    return c2;
                }
                this.o0 = 2;
            }
            if (this.o0 == 2) {
                d();
                this.o0 = 3;
                if (!this.p0.h()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.r0.close();
    }

    private void a(c cVar, long j, long j2) {
        int i;
        t tVar = cVar.o0;
        while (true) {
            int i2 = tVar.f10585c;
            int i3 = tVar.f10584b;
            if (j >= i2 - i3) {
                j -= i2 - i3;
                tVar = tVar.f;
            }
        }
        while (j2 > 0) {
            int min = (int) Math.min(tVar.f10585c - i, j2);
            this.s0.update(tVar.f10583a, (int) (tVar.f10584b + j), min);
            j2 -= min;
            tVar = tVar.f;
            j = 0;
        }
    }

    private void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
