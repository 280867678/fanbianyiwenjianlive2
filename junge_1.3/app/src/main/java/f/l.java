package f;

import d.j.b.d;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class l implements y {

    /* renamed from: b  reason: collision with root package name */
    public byte f3445b;

    /* renamed from: c  reason: collision with root package name */
    public final s f3446c;

    /* renamed from: d  reason: collision with root package name */
    public final Inflater f3447d;

    /* renamed from: e  reason: collision with root package name */
    public final m f3448e;

    /* renamed from: f  reason: collision with root package name */
    public final CRC32 f3449f = new CRC32();

    public l(y yVar) {
        d.d(yVar, "source");
        s sVar = new s(yVar);
        this.f3446c = sVar;
        Inflater inflater = new Inflater(true);
        this.f3447d = inflater;
        this.f3448e = new m(sVar, inflater);
    }

    @Override // f.y
    public z b() {
        return this.f3446c.b();
    }

    @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3448e.close();
    }

    @Override // f.y
    public long g(e eVar, long j) {
        long j2;
        d.d(eVar, "sink");
        boolean z = false;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (j == 0) {
            return 0L;
        } else {
            if (this.f3445b == 0) {
                this.f3446c.p(10L);
                byte z2 = this.f3446c.f3465b.z(3L);
                boolean z3 = ((z2 >> 1) & 1) == 1;
                if (z3) {
                    z(this.f3446c.f3465b, 0L, 10L);
                }
                s sVar = this.f3446c;
                sVar.p(2L);
                y("ID1ID2", 8075, sVar.f3465b.k());
                this.f3446c.j(8L);
                if (((z2 >> 2) & 1) == 1) {
                    this.f3446c.p(2L);
                    if (z3) {
                        z(this.f3446c.f3465b, 0L, 2L);
                    }
                    long D = this.f3446c.f3465b.D();
                    this.f3446c.p(D);
                    if (z3) {
                        j2 = D;
                        z(this.f3446c.f3465b, 0L, D);
                    } else {
                        j2 = D;
                    }
                    this.f3446c.j(j2);
                }
                if (((z2 >> 3) & 1) == 1) {
                    long y = this.f3446c.y((byte) 0, 0L, Long.MAX_VALUE);
                    if (y != -1) {
                        if (z3) {
                            z(this.f3446c.f3465b, 0L, y + 1);
                        }
                        this.f3446c.j(y + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (((z2 >> 4) & 1) == 1) {
                    z = true;
                }
                if (z) {
                    long y2 = this.f3446c.y((byte) 0, 0L, Long.MAX_VALUE);
                    if (y2 != -1) {
                        if (z3) {
                            z(this.f3446c.f3465b, 0L, y2 + 1);
                        }
                        this.f3446c.j(y2 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (z3) {
                    s sVar2 = this.f3446c;
                    sVar2.p(2L);
                    y("FHCRC", sVar2.f3465b.D(), (short) this.f3449f.getValue());
                    this.f3449f.reset();
                }
                this.f3445b = (byte) 1;
            }
            if (this.f3445b == 1) {
                long j3 = eVar.f3436c;
                long g2 = this.f3448e.g(eVar, j);
                if (g2 != -1) {
                    z(eVar, j3, g2);
                    return g2;
                }
                this.f3445b = (byte) 2;
            }
            if (this.f3445b == 2) {
                y("CRC", this.f3446c.z(), (int) this.f3449f.getValue());
                y("ISIZE", this.f3446c.z(), (int) this.f3447d.getBytesWritten());
                this.f3445b = (byte) 3;
                if (!this.f3446c.r()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    public final void y(String str, int i, int i2) {
        if (i2 != i) {
            String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
            d.c(format, "java.lang.String.format(this, *args)");
            throw new IOException(format);
        }
    }

    public final void z(e eVar, long j, long j2) {
        int i;
        t tVar = eVar.f3435b;
        while (true) {
            d.b(tVar);
            int i2 = tVar.f3470c;
            int i3 = tVar.f3469b;
            if (j >= i2 - i3) {
                j -= i2 - i3;
                tVar = tVar.f3473f;
            }
        }
        while (j2 > 0) {
            int min = (int) Math.min(tVar.f3470c - i, j2);
            this.f3449f.update(tVar.f3468a, (int) (tVar.f3469b + j), min);
            j2 -= min;
            tVar = tVar.f3473f;
            d.b(tVar);
            j = 0;
        }
    }
}
