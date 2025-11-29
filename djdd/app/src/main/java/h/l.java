package h;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: GzipSource.java */
/* loaded from: classes.dex */
public final class l implements y {

    /* renamed from: f  reason: collision with root package name */
    private static final byte f12494f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f12495g = 2;

    /* renamed from: h  reason: collision with root package name */
    private static final byte f12496h = 3;

    /* renamed from: i  reason: collision with root package name */
    private static final byte f12497i = 4;

    /* renamed from: j  reason: collision with root package name */
    private static final byte f12498j = 0;

    /* renamed from: k  reason: collision with root package name */
    private static final byte f12499k = 1;
    private static final byte l = 2;
    private static final byte m = 3;

    /* renamed from: b  reason: collision with root package name */
    private final e f12501b;

    /* renamed from: c  reason: collision with root package name */
    private final Inflater f12502c;

    /* renamed from: d  reason: collision with root package name */
    private final o f12503d;

    /* renamed from: a  reason: collision with root package name */
    private int f12500a = 0;

    /* renamed from: e  reason: collision with root package name */
    private final CRC32 f12504e = new CRC32();

    public l(y yVar) {
        if (yVar != null) {
            this.f12502c = new Inflater(true);
            this.f12501b = p.a(yVar);
            this.f12503d = new o(this.f12501b, this.f12502c);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    private void a(c cVar, long j2, long j3) {
        int i2;
        u uVar = cVar.f12467a;
        while (true) {
            int i3 = uVar.f12543c;
            int i4 = uVar.f12542b;
            if (j2 >= i3 - i4) {
                j2 -= i3 - i4;
                uVar = uVar.f12546f;
            }
        }
        while (j3 > 0) {
            int min = (int) Math.min(uVar.f12543c - i2, j3);
            this.f12504e.update(uVar.f12541a, (int) (uVar.f12542b + j2), min);
            j3 -= min;
            uVar = uVar.f12546f;
            j2 = 0;
        }
    }

    private void b() throws IOException {
        this.f12501b.i(10L);
        byte j2 = this.f12501b.a().j(3L);
        boolean z = ((j2 >> 1) & 1) == 1;
        if (z) {
            a(this.f12501b.a(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.f12501b.readShort());
        this.f12501b.skip(8L);
        if (((j2 >> 2) & 1) == 1) {
            this.f12501b.i(2L);
            if (z) {
                a(this.f12501b.a(), 0L, 2L);
            }
            long n = this.f12501b.a().n();
            this.f12501b.i(n);
            if (z) {
                a(this.f12501b.a(), 0L, n);
            }
            this.f12501b.skip(n);
        }
        if (((j2 >> 3) & 1) == 1) {
            long a2 = this.f12501b.a((byte) 0);
            if (a2 != -1) {
                if (z) {
                    a(this.f12501b.a(), 0L, a2 + 1);
                }
                this.f12501b.skip(a2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((j2 >> f12497i) & 1) == 1) {
            long a3 = this.f12501b.a((byte) 0);
            if (a3 != -1) {
                if (z) {
                    a(this.f12501b.a(), 0L, a3 + 1);
                }
                this.f12501b.skip(a3 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            a("FHCRC", this.f12501b.n(), (short) this.f12504e.getValue());
            this.f12504e.reset();
        }
    }

    @Override // h.y
    public z U() {
        return this.f12501b.U();
    }

    @Override // h.y
    public long c(c cVar, long j2) throws IOException {
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        } else if (j2 == 0) {
            return 0L;
        } else {
            if (this.f12500a == 0) {
                b();
                this.f12500a = 1;
            }
            if (this.f12500a == 1) {
                long j3 = cVar.f12468b;
                long c2 = this.f12503d.c(cVar, j2);
                if (c2 != -1) {
                    a(cVar, j3, c2);
                    return c2;
                }
                this.f12500a = 2;
            }
            if (this.f12500a == 2) {
                c();
                this.f12500a = 3;
                if (!this.f12501b.f()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12503d.close();
    }

    private void a(String str, int i2, int i3) throws IOException {
        if (i3 != i2) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    private void c() throws IOException {
        a("CRC", this.f12501b.l(), (int) this.f12504e.getValue());
        a("ISIZE", this.f12501b.l(), (int) this.f12502c.getBytesWritten());
    }
}
