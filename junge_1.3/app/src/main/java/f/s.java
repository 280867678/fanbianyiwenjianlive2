package f;

import d.j.b.d;
import f.a0.a;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class s implements g {

    /* renamed from: b  reason: collision with root package name */
    public final e f3465b = new e();

    /* renamed from: c  reason: collision with root package name */
    public boolean f3466c;

    /* renamed from: d  reason: collision with root package name */
    public final y f3467d;

    public s(y yVar) {
        d.d(yVar, "source");
        this.f3467d = yVar;
    }

    public boolean A(long j) {
        e eVar;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!this.f3466c) {
            do {
                eVar = this.f3465b;
                if (eVar.f3436c >= j) {
                    return true;
                }
            } while (this.f3467d.g(eVar, 8192) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // f.g, f.f
    public e a() {
        return this.f3465b;
    }

    @Override // f.y
    public z b() {
        return this.f3467d.b();
    }

    @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f3466c) {
            this.f3466c = true;
            this.f3467d.close();
            e eVar = this.f3465b;
            eVar.j(eVar.f3436c);
        }
    }

    @Override // f.y
    public long g(e eVar, long j) {
        d.d(eVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (true ^ this.f3466c) {
            e eVar2 = this.f3465b;
            if (eVar2.f3436c == 0 && this.f3467d.g(eVar2, 8192) == -1) {
                return -1L;
            }
            return this.f3465b.g(eVar, Math.min(j, this.f3465b.f3436c));
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // f.g
    public h h(long j) {
        if (A(j)) {
            return this.f3465b.h(j);
        }
        throw new EOFException();
    }

    @Override // f.g
    public String i(long j) {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            byte b2 = (byte) 10;
            long y = y(b2, 0L, j2);
            if (y != -1) {
                return a.a(this.f3465b, y);
            }
            if (j2 < Long.MAX_VALUE && A(j2) && this.f3465b.z(j2 - 1) == ((byte) 13) && A(1 + j2) && this.f3465b.z(j2) == b2) {
                return a.a(this.f3465b, j2);
            }
            e eVar = new e();
            e eVar2 = this.f3465b;
            eVar2.y(eVar, 0L, Math.min(32, eVar2.f3436c));
            StringBuilder i = b.a.a.a.a.i("\\n not found: limit=");
            i.append(Math.min(this.f3465b.f3436c, j));
            i.append(" content=");
            i.append(eVar.C().d());
            i.append("…");
            throw new EOFException(i.toString());
        }
        throw new IllegalArgumentException(("limit < 0: " + j).toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f3466c;
    }

    @Override // f.g
    public void j(long j) {
        if (!this.f3466c) {
            while (j > 0) {
                e eVar = this.f3465b;
                if (eVar.f3436c == 0 && this.f3467d.g(eVar, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f3465b.f3436c);
                this.f3465b.j(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f.g
    public short k() {
        p(2L);
        return this.f3465b.k();
    }

    @Override // f.g
    public int m() {
        p(4L);
        return this.f3465b.m();
    }

    @Override // f.g
    public String o() {
        return i(Long.MAX_VALUE);
    }

    @Override // f.g
    public void p(long j) {
        if (!A(j)) {
            throw new EOFException();
        }
    }

    @Override // f.g
    public boolean r() {
        if (!this.f3466c) {
            return this.f3465b.r() && this.f3467d.g(this.f3465b, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        d.d(byteBuffer, "sink");
        e eVar = this.f3465b;
        if (eVar.f3436c == 0 && this.f3467d.g(eVar, 8192) == -1) {
            return -1;
        }
        return this.f3465b.read(byteBuffer);
    }

    @Override // f.g
    public byte[] t(long j) {
        if (A(j)) {
            return this.f3465b.t(j);
        }
        throw new EOFException();
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("buffer(");
        i.append(this.f3467d);
        i.append(')');
        return i.toString();
    }

    @Override // f.g
    public long u() {
        byte z;
        p(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!A(i2)) {
                break;
            }
            z = this.f3465b.z(i);
            if ((z < ((byte) 48) || z > ((byte) 57)) && ((z < ((byte) 97) || z > ((byte) 102)) && (z < ((byte) 65) || z > ((byte) 70)))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            b.b.a.a.a.j(16);
            b.b.a.a.a.j(16);
            String num = Integer.toString(z, 16);
            d.c(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(num);
            throw new NumberFormatException(sb.toString());
        }
        return this.f3465b.u();
    }

    @Override // f.g
    public String v(Charset charset) {
        d.d(charset, "charset");
        this.f3465b.M(this.f3467d);
        e eVar = this.f3465b;
        eVar.getClass();
        d.d(charset, "charset");
        return eVar.E(eVar.f3436c, charset);
    }

    @Override // f.g
    public byte w() {
        p(1L);
        return this.f3465b.w();
    }

    @Override // f.g
    public int x(p pVar) {
        d.d(pVar, "options");
        if (!this.f3466c) {
            while (true) {
                int b2 = a.b(this.f3465b, pVar, true);
                if (b2 == -2) {
                    if (this.f3467d.g(this.f3465b, 8192) == -1) {
                        break;
                    }
                } else if (b2 != -1) {
                    this.f3465b.j(pVar.f3458b[b2].c());
                    return b2;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    public long y(byte b2, long j, long j2) {
        boolean z = true;
        if (!this.f3466c) {
            if (0 > j || j2 < j) {
                z = false;
            }
            if (z) {
                while (j < j2) {
                    long A = this.f3465b.A(b2, j, j2);
                    if (A != -1) {
                        return A;
                    }
                    e eVar = this.f3465b;
                    long j3 = eVar.f3436c;
                    if (j3 >= j2 || this.f3467d.g(eVar, 8192) == -1) {
                        return -1L;
                    }
                    j = Math.max(j, j3);
                }
                return -1L;
            }
            throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
        }
        throw new IllegalStateException("closed".toString());
    }

    public int z() {
        p(4L);
        int m = this.f3465b.m();
        return ((m & 255) << 24) | (((-16777216) & m) >>> 24) | ((16711680 & m) >>> 8) | ((65280 & m) << 8);
    }
}
