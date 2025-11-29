package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.C20026c;
import okhttp3.internal.http2.C20079b;
import okio.AbstractC20177d;
import okio.C20173c;

/* renamed from: okhttp3.internal.http2.h */
/* loaded from: classes.dex */
final class C20107h implements Closeable {

    /* renamed from: b */
    private static final Logger f62052b = Logger.getLogger(C20082c.class.getName());

    /* renamed from: c */
    private final AbstractC20177d f62054c;

    /* renamed from: d */
    private final boolean f62055d;

    /* renamed from: g */
    private boolean f62058g;

    /* renamed from: e */
    private final C20173c f62056e = new C20173c();

    /* renamed from: a */
    final C20079b.C20081b f62053a = new C20079b.C20081b(this.f62056e);

    /* renamed from: f */
    private int f62057f = 16384;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20107h(AbstractC20177d dVar, boolean z) {
        this.f62054c = dVar;
        this.f62055d = z;
    }

    /* renamed from: a */
    public synchronized void m7986a() throws IOException {
        if (this.f62058g) {
            throw new IOException("closed");
        } else if (this.f62055d) {
            if (f62052b.isLoggable(Level.FINE)) {
                f62052b.fine(C20026c.m8325a(">> CONNECTION %s", C20082c.f61909a.hex()));
            }
            this.f62054c.mo7378d(C20082c.f61909a.toByteArray());
            this.f62054c.flush();
        }
    }

    /* renamed from: a */
    public synchronized void m7978a(C20112k kVar) throws IOException {
        if (!this.f62058g) {
            this.f62057f = kVar.m7947d(this.f62057f);
            if (kVar.m7950c() != -1) {
                this.f62053a.m8108a(kVar.m7950c());
            }
            m7984a(0, 0, (byte) 4, (byte) 1);
            this.f62054c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m7983a(int i, int i2, List<C20077a> list) throws IOException {
        if (!this.f62058g) {
            this.f62053a.m8106a(list);
            long a = this.f62056e.m7488a();
            int min = (int) Math.min(this.f62057f - 4, a);
            long j = min;
            m7984a(i, min + 4, (byte) 5, a == j ? (byte) 4 : (byte) 0);
            this.f62054c.mo7374j(i2 & Integer.MAX_VALUE);
            this.f62054c.write(this.f62056e, j);
            if (a > j) {
                m7971b(i, a - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: b */
    public synchronized void m7972b() throws IOException {
        if (!this.f62058g) {
            this.f62054c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m7975a(boolean z, int i, int i2, List<C20077a> list) throws IOException {
        if (!this.f62058g) {
            m7969b(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m7974a(boolean z, int i, List<C20077a> list) throws IOException {
        if (!this.f62058g) {
            m7969b(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m7981a(int i, List<C20077a> list) throws IOException {
        if (!this.f62058g) {
            m7969b(false, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m7980a(int i, ErrorCode errorCode) throws IOException {
        if (this.f62058g) {
            throw new IOException("closed");
        } else if (errorCode.httpCode != -1) {
            m7984a(i, 4, (byte) 3, (byte) 0);
            this.f62054c.mo7374j(errorCode.httpCode);
            this.f62054c.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    public int m7968c() {
        return this.f62057f;
    }

    /* renamed from: a */
    public synchronized void m7973a(boolean z, int i, C20173c cVar, int i2) throws IOException {
        if (!this.f62058g) {
            byte b = 0;
            if (z) {
                b = (byte) 1;
            }
            m7985a(i, b, cVar, i2);
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    void m7985a(int i, byte b, C20173c cVar, int i2) throws IOException {
        m7984a(i, i2, (byte) 0, b);
        if (i2 > 0) {
            this.f62054c.write(cVar, i2);
        }
    }

    /* renamed from: b */
    public synchronized void m7970b(C20112k kVar) throws IOException {
        if (!this.f62058g) {
            int i = 0;
            m7984a(0, kVar.m7952b() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (kVar.m7956a(i)) {
                    this.f62054c.mo7372l(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.f62054c.mo7374j(kVar.m7951b(i));
                }
                i++;
            }
            this.f62054c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m7976a(boolean z, int i, int i2) throws IOException {
        if (!this.f62058g) {
            m7984a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.f62054c.mo7374j(i);
            this.f62054c.mo7374j(i2);
            this.f62054c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m7979a(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        if (this.f62058g) {
            throw new IOException("closed");
        } else if (errorCode.httpCode != -1) {
            m7984a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f62054c.mo7374j(i);
            this.f62054c.mo7374j(errorCode.httpCode);
            if (bArr.length > 0) {
                this.f62054c.mo7378d(bArr);
            }
            this.f62054c.flush();
        } else {
            throw C20082c.m8100a("errorCode.httpCode == -1", new Object[0]);
        }
    }

    /* renamed from: a */
    public synchronized void m7982a(int i, long j) throws IOException {
        if (this.f62058g) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            throw C20082c.m8100a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        } else {
            m7984a(i, 4, (byte) 8, (byte) 0);
            this.f62054c.mo7374j((int) j);
            this.f62054c.flush();
        }
    }

    /* renamed from: a */
    public void m7984a(int i, int i2, byte b, byte b2) throws IOException {
        if (f62052b.isLoggable(Level.FINE)) {
            f62052b.fine(C20082c.m8099a(false, i, i2, b, b2));
        }
        int i3 = this.f62057f;
        if (i2 > i3) {
            throw C20082c.m8100a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        } else if ((Integer.MIN_VALUE & i) == 0) {
            m7977a(this.f62054c, i2);
            this.f62054c.mo7371m(b & 255);
            this.f62054c.mo7371m(b2 & 255);
            this.f62054c.mo7374j(i & Integer.MAX_VALUE);
        } else {
            throw C20082c.m8100a("reserved bit set: %s", Integer.valueOf(i));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f62058g = true;
        this.f62054c.close();
    }

    /* renamed from: a */
    private static void m7977a(AbstractC20177d dVar, int i) throws IOException {
        dVar.mo7371m((i >>> 16) & 255);
        dVar.mo7371m((i >>> 8) & 255);
        dVar.mo7371m(i & 255);
    }

    /* renamed from: b */
    private void m7971b(int i, long j) throws IOException {
        while (j > 0) {
            int min = (int) Math.min(this.f62057f, j);
            long j2 = min;
            j -= j2;
            m7984a(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f62054c.write(this.f62056e, j2);
        }
    }

    /* renamed from: b */
    void m7969b(boolean z, int i, List<C20077a> list) throws IOException {
        if (!this.f62058g) {
            this.f62053a.m8106a(list);
            long a = this.f62056e.m7488a();
            int min = (int) Math.min(this.f62057f, a);
            long j = min;
            byte b = a == j ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            m7984a(i, min, (byte) 1, b);
            this.f62054c.write(this.f62056e, j);
            if (a > j) {
                m7971b(i, a - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
