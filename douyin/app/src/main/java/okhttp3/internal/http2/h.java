package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.b;
import okio.c;
import okio.d;

/* compiled from: Http2Writer.java */
/* loaded from: classes2.dex */
final class h implements Closeable {
    private static final Logger u0 = Logger.getLogger(c.class.getName());
    private final d o0;
    private final boolean p0;
    private boolean s0;
    private final c q0 = new c();
    final b.C0394b t0 = new b.C0394b(this.q0);
    private int r0 = 16384;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(d dVar, boolean z) {
        this.o0 = dVar;
        this.p0 = z;
    }

    private void c(int i, long j) throws IOException {
        while (j > 0) {
            int min = (int) Math.min(this.r0, j);
            long j2 = min;
            j -= j2;
            a(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.o0.b(this.q0, j2);
        }
    }

    public synchronized void Q() throws IOException {
        if (this.s0) {
            throw new IOException("closed");
        } else if (this.p0) {
            if (u0.isLoggable(Level.FINE)) {
                u0.fine(okhttp3.i0.c.a(">> CONNECTION %s", c.f10478a.hex()));
            }
            this.o0.write(c.f10478a.toByteArray());
            this.o0.flush();
        }
    }

    public int R() {
        return this.r0;
    }

    public synchronized void a(k kVar) throws IOException {
        if (!this.s0) {
            this.r0 = kVar.c(this.r0);
            if (kVar.b() != -1) {
                this.t0.a(kVar.b());
            }
            a(0, 0, (byte) 4, (byte) 1);
            this.o0.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void b(boolean z, int i, List<a> list) throws IOException {
        if (!this.s0) {
            a(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.s0 = true;
        this.o0.close();
    }

    public synchronized void flush() throws IOException {
        if (!this.s0) {
            this.o0.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void b(k kVar) throws IOException {
        if (!this.s0) {
            int i = 0;
            a(0, kVar.d() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (kVar.e(i)) {
                    this.o0.writeShort(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.o0.writeInt(kVar.a(i));
                }
                i++;
            }
            this.o0.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, int i2, List<a> list) throws IOException {
        if (!this.s0) {
            this.t0.a(list);
            long H = this.q0.H();
            int min = (int) Math.min(this.r0 - 4, H);
            long j = min;
            int i3 = (H > j ? 1 : (H == j ? 0 : -1));
            a(i, min + 4, (byte) 5, i3 == 0 ? (byte) 4 : (byte) 0);
            this.o0.writeInt(i2 & Integer.MAX_VALUE);
            this.o0.b(this.q0, j);
            if (i3 > 0) {
                c(i, H - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void b(int i, long j) throws IOException {
        if (this.s0) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            throw c.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        } else {
            a(i, 4, (byte) 8, (byte) 0);
            this.o0.writeInt((int) j);
            this.o0.flush();
        }
    }

    public synchronized void a(boolean z, int i, int i2, List<a> list) throws IOException {
        if (!this.s0) {
            a(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, List<a> list) throws IOException {
        if (!this.s0) {
            a(false, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, ErrorCode errorCode) throws IOException {
        if (this.s0) {
            throw new IOException("closed");
        } else if (errorCode.httpCode != -1) {
            a(i, 4, (byte) 3, (byte) 0);
            this.o0.writeInt(errorCode.httpCode);
            this.o0.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public synchronized void a(boolean z, int i, c cVar, int i2) throws IOException {
        if (!this.s0) {
            byte b2 = 0;
            if (z) {
                b2 = (byte) 1;
            }
            a(i, b2, cVar, i2);
        } else {
            throw new IOException("closed");
        }
    }

    void a(int i, byte b2, c cVar, int i2) throws IOException {
        a(i, i2, (byte) 0, b2);
        if (i2 > 0) {
            this.o0.b(cVar, i2);
        }
    }

    public synchronized void a(boolean z, int i, int i2) throws IOException {
        if (!this.s0) {
            a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.o0.writeInt(i);
            this.o0.writeInt(i2);
            this.o0.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        if (this.s0) {
            throw new IOException("closed");
        } else if (errorCode.httpCode != -1) {
            a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.o0.writeInt(i);
            this.o0.writeInt(errorCode.httpCode);
            if (bArr.length > 0) {
                this.o0.write(bArr);
            }
            this.o0.flush();
        } else {
            throw c.a("errorCode.httpCode == -1", new Object[0]);
        }
    }

    public void a(int i, int i2, byte b2, byte b3) throws IOException {
        if (u0.isLoggable(Level.FINE)) {
            u0.fine(c.a(false, i, i2, b2, b3));
        }
        int i3 = this.r0;
        if (i2 > i3) {
            throw c.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        } else if ((Integer.MIN_VALUE & i) == 0) {
            a(this.o0, i2);
            this.o0.writeByte(b2 & 255);
            this.o0.writeByte(b3 & 255);
            this.o0.writeInt(i & Integer.MAX_VALUE);
        } else {
            throw c.a("reserved bit set: %s", Integer.valueOf(i));
        }
    }

    private static void a(d dVar, int i) throws IOException {
        dVar.writeByte((i >>> 16) & 255);
        dVar.writeByte((i >>> 8) & 255);
        dVar.writeByte(i & 255);
    }

    void a(boolean z, int i, List<a> list) throws IOException {
        if (!this.s0) {
            this.t0.a(list);
            long H = this.q0.H();
            int min = (int) Math.min(this.r0, H);
            long j = min;
            int i2 = (H > j ? 1 : (H == j ? 0 : -1));
            byte b2 = i2 == 0 ? (byte) 4 : (byte) 0;
            if (z) {
                b2 = (byte) (b2 | 1);
            }
            a(i, min, (byte) 1, b2);
            this.o0.b(this.q0, j);
            if (i2 > 0) {
                c(i, H - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
